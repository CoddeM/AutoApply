package com.rahul.network

import com.rahul.model.JobPost
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class JobAggregator @Inject constructor(
    private val linkedInScraper: JobScraper,
    // private val indeedScraper: IndeedScraper (Add later)
) {
    suspend fun fetchAllSources(role: String, location: String, page: Int): List<JobPost> = coroutineScope {
        val linkedin = async { linkedInScraper.scrapeLinkedIn(role, location, page) }
        linkedin.await()
    }
}