package com.example.interviewpreparation.presentation.agency

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewpreparation.data.repository.AgencyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AgencyDetailViewModel(
    private val repository: AgencyRepository = AgencyRepository()
) : ViewModel() {
    private val _uiState =
        MutableStateFlow<AgencyDetailUiState>(AgencyDetailUiState.Loading)
    val state: StateFlow<AgencyDetailUiState> =
        _uiState.asStateFlow()

    fun loadAgency(id: Int) {
        viewModelScope.launch {
            _uiState.value = AgencyDetailUiState.Loading

            try {
                val agency = repository.getAgency(id)

                _uiState.value =
                    AgencyDetailUiState.Success(agency)
            } catch (e: Exception) {
                _uiState.value =
                    AgencyDetailUiState.Error(
                        e.message ?: "Something went wrong"
                    )
            }
        }
    }
}