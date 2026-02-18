package com.rahul.network

import com.rahul.model.JobPost

interface BaseScraper {
    val sourceName: String
    suspend fun scrape(keywords: String, location: String): List<JobPost>
}