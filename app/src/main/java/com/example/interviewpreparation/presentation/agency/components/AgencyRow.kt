package com.example.interviewpreparation.presentation.agency.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AgencyRow(
    name: String,
    abbreviation: String,
    launchCount: Int,
    onItemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding( vertical = 8.dp, horizontal = 16.dp)
            .clickable(
                onClick = onItemClick
            )
    ) {
    Column(
        modifier = Modifier
            .padding( 8.dp)
            .fillMaxWidth()
    ){
        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = abbreviation.ifBlank { "N/A" },
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "$launchCount launches",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
}