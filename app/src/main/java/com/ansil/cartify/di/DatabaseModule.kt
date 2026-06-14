package com.ansil.cartify.di

import android.content.Context
import androidx.room.Room
import com.ansil.cartify.data.local.dao.CartDao
import com.ansil.cartify.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {

        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "cartify_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCartDao(
        database: AppDatabase
    ): CartDao {

        return database.cartDao()
    }
}