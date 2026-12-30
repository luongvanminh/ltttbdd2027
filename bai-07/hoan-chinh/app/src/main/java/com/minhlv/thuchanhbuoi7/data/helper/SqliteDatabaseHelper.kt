package com.minhlv.thuchanhbuoi7.data.helper

import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import com.minhlv.thuchanhbuoi7.data.model.CategoryModel
import com.minhlv.thuchanhbuoi7.data.model.ProductModel
import com.minhlv.thuchanhbuoi7.data.model.UserModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val DB_NAME = "db_product.db"
private const val DB_VERSION = 3          // tăng phiên bản database

private const val CREATE_CATEGORY = """
    CREATE TABLE category(
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        name TEXT,
        "desc" TEXT
    )
"""

private const val CREATE_PRODUCT = """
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

private const val CREATE_USER = """
    CREATE TABLE users(
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        username TEXT NOT NULL UNIQUE COLLATE NOCASE,
        password_hash TEXT NOT NULL,
        salt TEXT NOT NULL
    )
"""

class SqliteDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION), BaseDatabaseHelper {

    // Chạy khi cài mới: tạo đủ các bảng
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_CATEGORY)
        db.execSQL(CREATE_PRODUCT)
        db.execSQL(CREATE_USER)
    }

    // Chạy khi phiên bản database cũ nhỏ hơn phiên bản mới
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        Log.d("SqliteDatabaseHelper", "Upgrade from $oldVersion to $newVersion")
        if (oldVersion < 2) {
            db.execSQL(CREATE_PRODUCT)
        }
        if (oldVersion < 3) {
            db.execSQL(CREATE_USER)
        }
    }

    // Category CRUD
    override suspend fun insertCategory(category: CategoryModel) {
        withContext(Dispatchers.IO) {
            writableDatabase.execSQL(
                """INSERT INTO category(name, "desc") VALUES (?, ?)""",
                arrayOf<Any?>(category.name, category.desc)
            )
        }
    }

    override suspend fun categories(): List<CategoryModel> = withContext(Dispatchers.IO) {
        readableDatabase.rawQuery(
            """SELECT id, name, "desc" FROM category""", null
        ).use { cursor ->
            buildList {
                while (cursor.moveToNext()) add(cursor.toCategory())
            }
        }
    }

    override suspend fun category(id: Int): CategoryModel? = withContext(Dispatchers.IO) {
        readableDatabase.rawQuery(
            """SELECT id, name, "desc" FROM category WHERE id = ?""",
            arrayOf(id.toString())
        ).use { cursor ->
            if (cursor.moveToFirst()) cursor.toCategory() else null
        }
    }

    override suspend fun updateCategory(category: CategoryModel) {
        withContext(Dispatchers.IO) {
            writableDatabase.execSQL(
                """UPDATE category SET name = ?, "desc" = ? WHERE id = ?""",
                arrayOf<Any?>(category.name, category.desc, category.id)
            )
        }
    }

    override suspend fun deleteCategory(id: Int) {
        withContext(Dispatchers.IO) {
            writableDatabase.execSQL(
                "DELETE FROM category WHERE id = ?",
                arrayOf<Any?>(id)
            )
        }
    }

    // Product CRUD
    override suspend fun insertProduct(product: ProductModel) {
        withContext(Dispatchers.IO) {
            writableDatabase.execSQL(
                """INSERT INTO product(name, price, img, "desc", catId)
                   VALUES (?, ?, ?, ?, ?)""",
                arrayOf<Any?>(
                    product.name, product.price, product.img, product.desc, product.catId
                )
            )
        }
    }

    override suspend fun products(): List<ProductModel> = withContext(Dispatchers.IO) {
        readableDatabase.rawQuery("SELECT * FROM product", null).use { cursor ->
            buildList {
                while (cursor.moveToNext()) add(cursor.toProduct())
            }
        }
    }

    override suspend fun product(id: Int): ProductModel? = withContext(Dispatchers.IO) {
        readableDatabase.rawQuery(
            "SELECT * FROM product WHERE id = ?",
            arrayOf(id.toString())
        ).use { cursor ->
            if (cursor.moveToFirst()) cursor.toProduct() else null
        }
    }

    override suspend fun updateProduct(product: ProductModel) {
        withContext(Dispatchers.IO) {
            writableDatabase.execSQL(
                """UPDATE product
                   SET name = ?, price = ?, img = ?, "desc" = ?, catId = ?
                   WHERE id = ?""",
                arrayOf<Any?>(
                    product.name, product.price, product.img, product.desc,
                    product.catId, product.id
                )
            )
        }
    }

    override suspend fun deleteProduct(id: Int) {
        withContext(Dispatchers.IO) {
            writableDatabase.execSQL(
                "DELETE FROM product WHERE id = ?",
                arrayOf<Any?>(id)
            )
        }
    }

    // User
    override suspend fun register(username: String, password: String): UserModel? =
        withContext(Dispatchers.IO) {
            val salt = PasswordHasher.newSalt()
            val hash = PasswordHasher.hash(password, salt)
            try {
                writableDatabase.compileStatement(
                    "INSERT INTO users(username, password_hash, salt) VALUES (?, ?, ?)"
                ).use { statement ->
                    statement.bindString(1, username)
                    statement.bindString(2, hash)
                    statement.bindString(3, salt)
                    UserModel(statement.executeInsert().toInt(), username)
                }
            } catch (e: SQLiteConstraintException) {
                null
            }
        }

    override suspend fun login(username: String, password: String): UserModel? =
        withContext(Dispatchers.IO) {
            readableDatabase.rawQuery(
                "SELECT id, username, password_hash, salt FROM users WHERE username = ?",
                arrayOf(username)
            ).use { cursor ->
                if (cursor.moveToFirst() &&
                    PasswordHasher.verify(password, cursor.getString(3), cursor.getString(2))
                ) {
                    UserModel(cursor.getInt(0), cursor.getString(1))
                } else {
                    null
                }
            }
        }

    // Chuyển dòng hiện tại của Cursor thành đối tượng
    private fun Cursor.toCategory() = CategoryModel(
        id = getInt(getColumnIndexOrThrow("id")),
        name = getString(getColumnIndexOrThrow("name")).orEmpty(),
        desc = getString(getColumnIndexOrThrow("desc")).orEmpty()
    )

    private fun Cursor.toProduct() = ProductModel(
        id = getInt(getColumnIndexOrThrow("id")),
        name = getString(getColumnIndexOrThrow("name")).orEmpty(),
        price = getInt(getColumnIndexOrThrow("price")),
        img = getString(getColumnIndexOrThrow("img")).orEmpty(),
        desc = getString(getColumnIndexOrThrow("desc")).orEmpty(),
        catId = getInt(getColumnIndexOrThrow("catId"))
    )
}
