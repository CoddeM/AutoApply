package com.rahul.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "applied_jobs")
data class AppliedJobEntity(
    @PrimaryKey val jobUrl: String, // URL is a unique ID
    val title: String,
    val company: String,
    val location: String,
    val source: String,
    val appliedDate: Long = System.currentTimeMillis(),
    val status: String = "Applied" // Can later change to "Interviewing", "Rejected"
)