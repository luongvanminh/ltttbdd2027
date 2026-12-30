package com.minhlv.thuchanhbuoi7.data.helper

import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.minhlv.thuchanhbuoi7.data.model.CategoryModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val DB_NAME = "db_product.db"
private const val DB_VERSION = 1

private const val CREATE_CATEGORY = """
    CREATE TABLE category(
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        name TEXT,
        "desc" TEXT
    )
"""

class SqliteDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION), BaseDatabaseHelper {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_CATEGORY)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Chưa có phiên bản mới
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

    // Chuyển dòng hiện tại của Cursor thành đối tượng
    private fun Cursor.toCategory() = CategoryModel(
        id = getInt(getColumnIndexOrThrow("id")),
        name = getString(getColumnIndexOrThrow("name")).orEmpty(),
        desc = getString(getColumnIndexOrThrow("desc")).orEmpty()
    )
}
