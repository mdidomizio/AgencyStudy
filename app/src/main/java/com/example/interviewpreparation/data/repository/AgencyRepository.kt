package com.example.interviewpreparation.data.repository

import com.example.interviewpreparation.data.remote.RetrofitInstance
import com.example.interviewpreparation.data.remote.dto.AgencyDto
import com.example.interviewpreparation.data.remote.dto.AgencyResponseDto

class AgencyRepository {
    private val api = RetrofitInstance.api
    suspend fun getAgencies(): List<AgencyDto> {
        // So the repository converts:
       // AgencyResponseDto -> results -> List<AgencyDto>
        return api.getAgencies().results
    }

    suspend fun getAgency(id: Int): AgencyDto {
        return api.getAgency(id)
    }
}