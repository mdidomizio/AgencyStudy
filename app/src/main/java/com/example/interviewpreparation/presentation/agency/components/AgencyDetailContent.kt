package com.example.interviewpreparation.presentation.agency.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.interviewpreparation.data.remote.dto.AgencyDto

@Composable
fun AgencyDetailContent(
    agency: AgencyDto,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = agency.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = agency.abbrev.ifBlank { "N/A" },
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Founded in ${agency.foundingYear ?: "UnKnown"}",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Description:",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = agency.description ?: "No description available",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Launch Statistics:",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "Successful launches: ${agency.successfulLaunches }",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Failed launches: ${agency.failedLaunches }",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}