package com.rahul.network

import android.util.Log
import com.rahul.model.JobPost
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JobScraper @Inject constructor() {

    suspend fun scrapeLinkedIn(jobTitle: String, location: String, page: Int = 0): List<JobPost> = withContext(Dispatchers.IO) {
        val jobs = mutableListOf<JobPost>()
        try {
            val encodedTitle = java.net.URLEncoder.encode(jobTitle, "UTF-8")
            val encodedLocation = java.net.URLEncoder.encode(location, "UTF-8")

            // Use both keywords and location in the URL
            val start = page * 25
            val url = "https://www.linkedin.com/jobs/search?keywords=$encodedTitle&location=$encodedLocation&start=$start"

            val doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .get()

            val elements = doc.select("div.base-card")

            for (element in elements) {
                val title = element.select(".base-search-card__title").text().trim()
                val company = element.select(".base-search-card__subtitle").text().trim()
                val location = element.select(".job-search-card__location").text().trim()
                val link = element.select("a.base-card__full-link").attr("href")

                if (title.isNotEmpty()) {
                    jobs.add(JobPost(title, company, location, link, "LinkedIn"))
                }
            }
        } catch (e: Exception) {
            Log.e("Scraper", "Error: ${e.message}")
            e.printStackTrace()
        }
        return@withContext jobs
    }
}