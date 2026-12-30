import Foundation
import SQLite3

// actor: mỗi lúc chỉ một lệnh được dùng database, và chạy ngoài luồng giao diện
actor SqliteDatabaseHelper: BaseDatabaseHelper {
    private static let dbName = "db_product.db"
    private static let dbVersion = 3      // tăng phiên bản database

    private static let createCategory = """
        CREATE TABLE category(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT,
            "desc" TEXT
        )
        """

    private static let createProduct = """
        CREATE TABLE product(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT,
            price INTEGER,
            img TEXT,
            "desc" TEXT,
            catId INTEGER,
            FOREIGN KEY (catId) REFERENCES category(id) ON DELETE CASCADE
        )
        """

    private static let createUser = """
        CREATE TABLE users(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            username TEXT NOT NULL UNIQUE COLLATE NOCASE,
            password_hash TEXT NOT NULL,
            salt TEXT NOT NULL
        )
        """

    private var db: OpaquePointer?      // database đang mở, nil: chưa mở

    // Chạy khi máy chưa có file database
    private func onCreate() {
        execute(Self.createCategory)
        execute(Self.createProduct)
        execute(Self.createUser)
    }

    // Chạy khi phiên bản database cũ nhỏ hơn phiên bản mới
    private func onUpgrade(from oldVersion: Int) {
        if oldVersion < 2 {
            execute(Self.createProduct)
        }
        if oldVersion < 3 {
            execute(Self.createUser)
        }
    }

    // Category CRUD
    func insertCategory(_ category: CategoryModel) {
        run("INSERT INTO category(name, \"desc\") VALUES (?, ?)", [category.name, category.desc])
    }

    func categories() -> [CategoryModel] {
        query("SELECT id, name, \"desc\" FROM category", row: toCategory)
    }

    func category(id: Int) -> CategoryModel? {
        query("SELECT id, name, \"desc\" FROM category WHERE id = ?", [id], row: toCategory).first
    }

    func updateCategory(_ category: CategoryModel) {
        guard let id = category.id else { return }
        run("UPDATE category SET name = ?, \"desc\" = ? WHERE id = ?", [category.name, category.desc, id])
    }

    func deleteCategory(id: Int) {
        run("DELETE FROM category WHERE id = ?", [id])
    }

    // Product CRUD
    func insertProduct(_ product: ProductModel) {
        run(
            "INSERT INTO product(name, price, img, \"desc\", catId) VALUES (?, ?, ?, ?, ?)",
            [product.name, product.price, product.img, product.desc, product.catId]
        )
    }

    func products() -> [ProductModel] {
        query("SELECT id, name, price, img, \"desc\", catId FROM product", row: toProduct)
    }

    func product(id: Int) -> ProductModel? {
        query(
            "SELECT id, name, price, img, \"desc\", catId FROM product WHERE id = ?", [id],
            row: toProduct
        ).first
    }

    func updateProduct(_ product: ProductModel) {
        guard let id = product.id else { return }
        run(
            "UPDATE product SET name = ?, price = ?, img = ?, \"desc\" = ?, catId = ? WHERE id = ?",
            [product.name, product.price, product.img, product.desc, product.catId, id]
        )
    }

    func deleteProduct(id: Int) {
        run("DELETE FROM product WHERE id = ?", [id])
    }

    // User
    func register(username: String, password: String) -> UserModel? {
        let salt = PasswordHasher.newSalt()
        let hash = PasswordHasher.hash(password, salt: salt)
        // Trùng tên thì UNIQUE làm lệnh INSERT bị lỗi, run trả về false
        guard run(
            "INSERT INTO users(username, password_hash, salt) VALUES (?, ?, ?)",
            [username, hash, salt]
        ) else { return nil }
        return UserModel(id: Int(sqlite3_last_insert_rowid(db)), username: username)
    }

    func login(username: String, password: String) -> UserModel? {
        let rows = query(
            "SELECT id, username, password_hash, salt FROM users WHERE username = ?", [username],
            row: { (user: UserModel(id: int($0, 0), username: text($0, 1)), hash: text($0, 2), salt: text($0, 3)) }
        )
        guard let row = rows.first,
              PasswordHasher.verify(password, salt: row.salt, expectedHash: row.hash)
        else { return nil }
        return row.user
    }

    // Chuyển dòng hiện tại của kết quả thành đối tượng
    private func toCategory(_ row: OpaquePointer?) -> CategoryModel {
        CategoryModel(id: int(row, 0), name: text(row, 1), desc: text(row, 2))
    }

    private func toProduct(_ row: OpaquePointer?) -> ProductModel {
        ProductModel(
            id: int(row, 0), name: text(row, 1), price: int(row, 2),
            img: text(row, 3), desc: text(row, 4), catId: int(row, 5)
        )
    }

    // MARK: - Phần dùng chung cho mọi bảng

    // Mở database ở lần dùng đầu tiên, tạo bảng hoặc nâng cấp nếu cần
    private func open() {
        guard db == nil else { return }
        let path = URL.documentsDirectory.appending(path: Self.dbName).path(percentEncoded: false)
        print("Database:", path)
        guard sqlite3_open(path, &db) == SQLITE_OK else {
            printError()
            return
        }

        // user_version là số phiên bản SQLite ghi sẵn trong file, file mới tạo thì bằng 0
        let oldVersion = query("PRAGMA user_version", row: { int($0, 0) }).first ?? 0
        if oldVersion == 0 {
            onCreate()
        } else if oldVersion < Self.dbVersion {
            print("Upgrade from \(oldVersion) to \(Self.dbVersion)")
            onUpgrade(from: oldVersion)
        }
        execute("PRAGMA user_version = \(Self.dbVersion)")
    }

    // Chạy một câu lệnh không có dấu ?
    private func execute(_ sql: String) {
        if sqlite3_exec(db, sql, nil, nil, nil) != SQLITE_OK { printError() }
    }

    // Chạy lệnh INSERT, UPDATE, DELETE. Trả về false nếu có lỗi
    @discardableResult
    private func run(_ sql: String, _ values: [Any] = []) -> Bool {
        guard let statement = prepare(sql, values) else { return false }
        defer { sqlite3_finalize(statement) }      // luôn dọn dẹp khi hàm kết thúc
        guard sqlite3_step(statement) == SQLITE_DONE else {
            printError()
            return false
        }
        return true
    }

    // Chạy lệnh SELECT, mỗi dòng kết quả được hàm row chuyển thành một đối tượng
    private func query<T>(_ sql: String, _ values: [Any] = [], row: (OpaquePointer?) -> T) -> [T] {
        guard let statement = prepare(sql, values) else { return [] }
        defer { sqlite3_finalize(statement) }
        var list: [T] = []
        while sqlite3_step(statement) == SQLITE_ROW {
            list.append(row(statement))
        }
        return list
    }

    // Chuẩn bị câu lệnh, rồi đưa từng giá trị vào dấu ?
    private func prepare(_ sql: String, _ values: [Any]) -> OpaquePointer? {
        open()
        var statement: OpaquePointer?
        guard sqlite3_prepare_v2(db, sql, -1, &statement, nil) == SQLITE_OK else {
            printError()
            return nil
        }
        // Báo cho SQLite tự giữ một bản của chuỗi chữ
        let transient = unsafeBitCast(-1, to: sqlite3_destructor_type.self)
        for (index, value) in values.enumerated() {
            let position = Int32(index + 1)        // dấu ? đầu tiên là số 1
            if let number = value as? Int {
                sqlite3_bind_int64(statement, position, Int64(number))
            } else {
                sqlite3_bind_text(statement, position, "\(value)", -1, transient)
            }
        }
        return statement
    }

    // Đọc một cột của dòng hiện tại, cột đầu tiên là số 0
    private func int(_ row: OpaquePointer?, _ column: Int32) -> Int {
        Int(sqlite3_column_int64(row, column))
    }

    private func text(_ row: OpaquePointer?, _ column: Int32) -> String {
        sqlite3_column_text(row, column).map { String(cString: $0) } ?? ""
    }

    private func printError() {
        print("SQLite error:", String(cString: sqlite3_errmsg(db)))
    }
}
