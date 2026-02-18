package com.rahul.database.di

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rahul.database.data.AppliedJobDao
import com.rahul.database.data.ProfileDao
import com.rahul.database.entity.AppliedJobEntity
import com.rahul.database.entity.ProfileEntity

@Database(
    entities = [
        ProfileEntity::class,
        AppliedJobEntity::class // Add the new entity here
    ],
    version = 3, // Bump this up
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun appliedJobDao(): AppliedJobDao // Add the new DAO here
}