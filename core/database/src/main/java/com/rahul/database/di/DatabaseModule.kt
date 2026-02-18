package com.rahul.database.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.rahul.database.di.AppDatabase // Ensure this import is correct
import com.rahul.database.data.AppliedJobDao
import com.rahul.database.data.ProfileDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    // Move the Migration inside or keep it as a private property of the object
    private val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("""
                CREATE TABLE IF NOT EXISTS `applied_jobs` (
                    `jobUrl` TEXT NOT NULL, 
                    `title` TEXT NOT NULL, 
                    `company` TEXT NOT NULL, 
                    `location` TEXT NOT NULL, 
                    `source` TEXT NOT NULL, 
                    `appliedDate` INTEGER NOT NULL, 
                    PRIMARY KEY(`jobUrl`)
                )
            """.trimIndent())
        }
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "auto_apply_db"
        )
            .addMigrations(MIGRATION_2_3)
            .fallbackToDestructiveMigrationOnDowngrade()
            .build()
    }

    @Provides
    fun provideProfileDao(db: AppDatabase): ProfileDao = db.profileDao()

    @Provides
    fun provideAppliedJobDao(db: AppDatabase): AppliedJobDao = db.appliedJobDao()
}