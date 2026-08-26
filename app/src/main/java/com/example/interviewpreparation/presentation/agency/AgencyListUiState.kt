package com.example.interviewpreparation.presentation.agency

import com.example.interviewpreparation.data.remote.dto.AgencyDto

sealed interface AgencyListUiState {
    data object Loading : AgencyListUiState

    data class Success(
        val agencies: List<AgencyDto>
    ) : AgencyListUiState

    data class Error(
        val message: String
    ) : AgencyListUiState
}