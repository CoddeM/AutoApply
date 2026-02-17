package com.rahul.dashboard

import androidx.lifecycle.ViewModel
import com.rahul.database.data.ProfileDao
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val profileDao: ProfileDao
) : ViewModel() {
    // We observe the profile to show the user's name on the dashboard
    val profileState = profileDao.getProfile()
}