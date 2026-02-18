package com.rahul.model

data class JobPost(
    val title: String,
    val company: String,
    val location: String,
    val jobUrl: String,
    val source: String // e.g., "LinkedIn"
)