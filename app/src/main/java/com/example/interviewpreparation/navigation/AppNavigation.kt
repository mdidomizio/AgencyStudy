package com.example.interviewpreparation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.interviewpreparation.navigation.Route.AGENCY_DETAIL_ROUTE
import com.example.interviewpreparation.navigation.Route.AGENCY_LIST
import com.example.interviewpreparation.presentation.agency.AgenciesListScreen
import com.example.interviewpreparation.presentation.agency.AgencyDetailScreen
import com.example.interviewpreparation.presentation.agency.AgencyDetailViewModel
import com.example.interviewpreparation.presentation.agency.AgencyListViewModel

@Composable
fun AppNavigation(){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AGENCY_LIST
    ) {
        composable(AGENCY_LIST) {
            val viewModel: AgencyListViewModel = viewModel()
            AgenciesListScreen(
                viewModel = viewModel,
                onAgencyClick = { agencyId ->
                    navController.navigate(
                        Route.agencyDetail(agencyId)
                    )
                }
            )
        }
        composable (
            route = AGENCY_DETAIL_ROUTE,
            arguments = listOf(
                navArgument("agencyId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val agencyId = backStackEntry
                .arguments
                ?.getInt("agencyId")
                ?: return@composable

            val viewModel: AgencyDetailViewModel = viewModel()

                AgencyDetailScreen(
                    agencyId =  agencyId,
                    viewModel = viewModel
                )
        }
    }
}