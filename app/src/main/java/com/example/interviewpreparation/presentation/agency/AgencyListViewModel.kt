package com.example.interviewpreparation.presentation.agency

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewpreparation.data.repository.AgencyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AgencyListViewModel (
    private val repository: AgencyRepository = AgencyRepository()
) : ViewModel() {
    private val _uiState =
        MutableStateFlow<AgencyListUiState>(AgencyListUiState.Loading)
    val uiState: StateFlow<AgencyListUiState> =
        _uiState.asStateFlow()

    init {
        loadAgencies()
    }

    private fun loadAgencies() {
        viewModelScope.launch {
            _uiState.value = AgencyListUiState.Loading

            try {
                val agencies = repository.getAgencies()

                _uiState.value = AgencyListUiState.Success(
                    agencies = agencies
                )
            } catch (e: Exception) {
                _uiState.value = AgencyListUiState.Error(
                    message = e.message ?: "Something went wrong"
                )
            }
        }
    }

}