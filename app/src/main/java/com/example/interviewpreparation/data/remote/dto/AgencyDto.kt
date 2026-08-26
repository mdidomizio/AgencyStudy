package com.example.interviewpreparation.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AgencyDto(
    val id: Int,
    val name: String,
    val abbrev: String,
    val description: String?,

    @SerialName("founding_year")
    val foundingYear: String?,

    @SerialName("total_launch_count")
    val totalLaunchCount: Int = 0,

    @SerialName("successful_launches")
    val successfulLaunches: Int = 0,

    @SerialName("failed_launches")
    val failedLaunches: Int = 0
)
