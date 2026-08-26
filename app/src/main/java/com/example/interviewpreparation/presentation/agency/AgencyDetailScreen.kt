package com.example.interviewpreparation.presentation.agency

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.interviewpreparation.presentation.agency.components.AgencyDetailContent
import com.example.interviewpreparation.presentation.agency.components.ErrorContent
import com.example.interviewpreparation.presentation.agency.components.LoadingContent

@Composable
fun AgencyDetailScreen (
    agencyId: Int,
    viewModel: AgencyDetailViewModel
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(agencyId) {
        viewModel.loadAgency(agencyId)
    }

    when (val state = uiState) {
        AgencyDetailUiState.Loading ->{
            LoadingContent()
        }
        is AgencyDetailUiState.Success -> {
            AgencyDetailContent(
                agency = state.agency
            )
        }
        is AgencyDetailUiState.Error -> {
            ErrorContent(
                message = state.message
            )
        }
    }
}