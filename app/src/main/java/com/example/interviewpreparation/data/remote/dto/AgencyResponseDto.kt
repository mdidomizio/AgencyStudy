package com.example.interviewpreparation.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AgencyResponseDto (
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<AgencyDto>
)