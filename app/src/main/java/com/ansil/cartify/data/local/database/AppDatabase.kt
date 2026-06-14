package com.ansil.cartify.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ansil.cartify.data.local.dao.CartDao
import com.ansil.cartify.data.local.entity.CartEntity

@Database(
    entities = [CartEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun cartDao(): CartDao
}