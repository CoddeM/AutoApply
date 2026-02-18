package com.rahul.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "jobs", indices = [Index(value = ["jobUrl"], unique = true)])
data class JobEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val company: String,
    val location: String,
    val jobUrl: String,
    val source: String,
    val dateAdded: Long = System.currentTimeMillis()
)