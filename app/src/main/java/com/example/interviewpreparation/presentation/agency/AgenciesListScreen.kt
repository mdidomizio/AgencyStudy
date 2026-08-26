package com.example.interviewpreparation.presentation.agency

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.interviewpreparation.presentation.agency.components.AgencyListContent
import com.example.interviewpreparation.presentation.agency.components.ErrorContent
import com.example.interviewpreparation.presentation.agency.components.LoadingContent

@Composable
fun AgenciesListScreen(
    modifier: Modifier = Modifier,
    onAgencyClick: (Int) -> Unit,
    viewModel: AgencyListViewModel
){
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    when (state) {
        AgencyListUiState.Loading -> { LoadingContent() }
        is AgencyListUiState.Success -> {
            AgencyListContent(
                agencies = (state as AgencyListUiState.Success).agencies,
                onAgencyItemClick = onAgencyClick
            )
        }
        is AgencyListUiState.Error -> {
            ErrorContent(
                message = (state as AgencyListUiState.Error).message
            )
        }
    }
}