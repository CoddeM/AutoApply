package com.rahul.database.di

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rahul.database.data.ProfileDao
import com.rahul.database.entity.ProfileEntity

@Database(entities = [ProfileEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
}