package com.minhlv.thuchanhbuoi7.data.helper

import android.content.Context

object DatabaseService {
    lateinit var instance: BaseDatabaseHelper
        private set

    fun init(context: Context) {
        if (!::instance.isInitialized) {
            instance = SqliteDatabaseHelper(context.applicationContext)
        }
    }
}
