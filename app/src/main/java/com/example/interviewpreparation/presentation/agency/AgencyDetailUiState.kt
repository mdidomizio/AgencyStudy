package com.example.interviewpreparation.presentation.agency

import com.example.interviewpreparation.data.remote.dto.AgencyDto

sealed interface AgencyDetailUiState {
    data object Loading : AgencyDetailUiState

    data class Success(
        val agency: AgencyDto
    ) : AgencyDetailUiState

    data class Error(
        val message: String
    ) : AgencyDetailUiState
}