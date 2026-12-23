package com.wuxuanan.interviewstockboard.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.wuxuanan.interviewstockboard.data.StockRepository
import com.wuxuanan.interviewstockboard.data.stockApiService
import com.wuxuanan.interviewstockboard.ui.feature.market.MarketScreenRoute
import com.wuxuanan.interviewstockboard.ui.feature.start.StartingScreen
import com.wuxuanan.interviewstockboard.ui.feature.stockDetail.StockDetailScreenRoute
import com.wuxuanan.interviewstockboard.utils.ViewModelFactory

@Composable
fun AppNavHost(
    navHostController: NavHostController = rememberNavController(),
){
    val viewModelFactory = ViewModelFactory

    NavHost(
        startDestination = Route.Start,
        navController = navHostController
    ){
        composable<Route.Start> {
            StartingScreen(onEnterMarket = {
                navHostController.navigate(Route.Market) {
                    popUpTo(Route.Start) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            })
        }

        composable<Route.Market> {
            val stockRepository = StockRepository(stockApiService = stockApiService)
            MarketScreenRoute(
                viewModel = viewModelFactory.getMarketViewModel(stockRepository)
            ){ code ->
                navHostController.navigate(Route.StockDetail(code = code))
            }
        }

        composable<Route.StockDetail>{
            val stockRepository = StockRepository(stockApiService = stockApiService)
            val viewModel = viewModelFactory.getStockDetailViewModel(stockRepository)
            val route = it.toRoute<Route.StockDetail>()

            StockDetailScreenRoute(
                viewModel = viewModel,
                code = route.code,
                onBackClick = {
                    navHostController.popBackStack()
                }
            )
        }
    }
}
