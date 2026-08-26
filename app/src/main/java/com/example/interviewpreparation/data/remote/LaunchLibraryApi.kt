package com.example.interviewpreparation.data.remote

import com.example.interviewpreparation.data.remote.dto.AgencyDto
import com.example.interviewpreparation.data.remote.dto.AgencyResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface LaunchLibraryApi {
    @GET("agencies/")
    suspend fun getAgencies(
        @Query("mode") mode: String = "detailed"
    ): AgencyResponseDto

    @GET("agencies/{id}")
    suspend fun getAgency(
        @Path("id") id: Int
    ): AgencyDto
}