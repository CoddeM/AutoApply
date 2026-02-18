package com.rahul.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rahul.database.data.AppliedJobDao
import com.rahul.database.data.ProfileDao
import com.rahul.database.entity.AppliedJobEntity
import com.rahul.model.JobPost
import com.rahul.network.JobScraper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val profileDao: ProfileDao,
    private val jobScraper: JobScraper,
    private val appliedJobDao: AppliedJobDao
) : ViewModel() {

    val profileState = profileDao.getProfile()

    private val _jobs = MutableStateFlow<List<JobPost>>(emptyList())
    val jobs = _jobs.asStateFlow()

    private val _isScanning = MutableStateFlow(false)
    val isScanning = _isScanning.asStateFlow()
    val appliedJobs: StateFlow<List<AppliedJobEntity>> = appliedJobDao.getAllAppliedJobs()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // In your ViewModel, create a StateFlow for the count
    val appliedCount: StateFlow<Int> = appliedJobDao.getAllAppliedJobs()
        .map { it.size }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )
    fun findJobs(role: String? = null, location: String? = null) {
        viewModelScope.launch {
            val currentProfile = profileState.firstOrNull()

            // Use provided values OR database values OR defaults
            val searchTitle = role ?: currentProfile?.targetRole ?: "Android Developer"
            val searchLocation = location ?: currentProfile?.preferredLocation ?: "Remote"

            _isScanning.value = true
            val foundJobs = jobScraper.scrapeLinkedIn(searchTitle, searchLocation)
            _jobs.value = foundJobs
            _isScanning.value = false
        }
    }

    fun markAsApplied(job: JobPost) {
        viewModelScope.launch {
            val entity = AppliedJobEntity(
                jobUrl = job.jobUrl,
                title = job.title,
                company = job.company,
                location = job.location,
                source = job.source,
                appliedDate = System.currentTimeMillis()
            )
            appliedJobDao.insertAppliedJob(entity)
        }
    }
}