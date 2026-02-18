package com.rahul.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class ProfileEntity(
    @PrimaryKey val id: Int = 0, // We use a fixed ID because there is only ONE user profile
    val fullName: String,
    val email: String,
    val phoneNumber: String,
    val linkedInUrl: String,
    val githubUrl: String,
    val portfolioUrl: String,
    val currentRole: String,
    val targetSalary: String, // e.g., "7 LPA"
    val targetRole: String, // Added in last step
    val preferredLocation: String // Add this now!
)