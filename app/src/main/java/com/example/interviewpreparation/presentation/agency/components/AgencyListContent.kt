package com.example.interviewpreparation.presentation.agency.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.interviewpreparation.data.remote.dto.AgencyDto

@Composable
fun AgencyListContent(
    agencies: List<AgencyDto>,
    onAgencyItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = agencies,
            key = { agency -> agency.id }
        ) { agency ->
            AgencyRow(
                name = agency.name,
                abbreviation = agency.abbrev,
                launchCount = agency.totalLaunchCount,
                onItemClick = { onAgencyItemClick(agency.id) }
            )
        }
    }
}