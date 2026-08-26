package com.example.interviewpreparation.navigation

object Route {
    const val AGENCY_LIST = "agency_list"
    const val AGENCY_DETAIL_ROUTE = "agency/{agencyId}"
    
    fun agencyDetail(agencyId: Int): String {
        return "agency/$agencyId"
    }
}