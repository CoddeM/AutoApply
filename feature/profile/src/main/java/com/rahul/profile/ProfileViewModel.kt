package com.rahul.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rahul.database.data.ProfileDao
import com.rahul.database.entity.ProfileEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileDao: ProfileDao
) : ViewModel() {

    val profileState = profileDao.getProfile()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    // Channel for "one-time" events like Navigation or Toasts
    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    sealed class UiEvent {
        object Success : UiEvent()
        data class Error(val message: String) : UiEvent()
    }

    fun saveProfile(name: String, email: String, phone: String, linkedIn: String, salary: String, role: String, location: String) {
        // Simple Validation
        if (name.isBlank() || email.isBlank()) {
            viewModelScope.launch { _uiEvent.send(UiEvent.Error("Please fill in Name and Email")) }
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val profile = ProfileEntity(
                    fullName = name,
                    email = email,
                    phoneNumber = phone,
                    linkedInUrl = linkedIn,
                    githubUrl = "",
                    portfolioUrl = "",
                    currentRole = "",
                    targetSalary = salary,
                    targetRole = role,
                    preferredLocation = location
                )
                profileDao.upsertProfile(profile)
                _uiEvent.send(UiEvent.Success) // Trigger success event
            } catch (e: Exception) {
                _uiEvent.send(UiEvent.Error("Could not save: ${e.message}"))
            } finally {
                _isLoading.value = false
            }
        }
    }
}