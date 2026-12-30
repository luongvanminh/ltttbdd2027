// Cả ứng dụng dùng chung một database
nonisolated enum DatabaseService {
    static let instance: any BaseDatabaseHelper = SqliteDatabaseHelper()
}
