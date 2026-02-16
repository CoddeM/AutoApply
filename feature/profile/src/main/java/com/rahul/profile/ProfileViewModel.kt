package com.rahul.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rahul.database.data.ProfileDao
import com.rahul.database.entity.ProfileEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileDao: ProfileDao
) : ViewModel() {

    // This holds the current profile data from the database
    val profileState = profileDao.getProfile()

    fun saveProfile(
        name: String,
        email: String,
        phone: String,
        linkedIn: String,
        salary: String
    ) {
        viewModelScope.launch {
            val profile = ProfileEntity(
                fullName = name,
                email = email,
                phoneNumber = phone,
                linkedInUrl = linkedIn,
                githubUrl = "",      // Add these later
                portfolioUrl = "",
                currentRole = "",
                targetSalary = salary
            )
            profileDao.upsertProfile(profile)
        }
    }
}