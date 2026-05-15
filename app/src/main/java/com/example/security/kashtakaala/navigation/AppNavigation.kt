package com.example.security.kashtakaala.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.security.kashtakaala.auth.rememberAuthState
import com.example.security.kashtakaala.ui.screens.*

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val HOME = "home"
    const val CATALOG = "catalog"
    const val ESTIMATOR = "estimator?designId={designId}"
    const val QUOTE = "quote?quoteId={quoteId}"
    const val PORTFOLIO = "portfolio"
    const val PORTFOLIO_EDIT = "portfolio_edit"

    fun createEstimatorRoute(designId: String? = null) = 
        if (designId != null) "estimator?designId=$designId" else "estimator"
        
    fun createQuoteRoute(quoteId: Int? = null) = 
        if (quoteId != null) "quote?quoteId=$quoteId" else "quote"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val user by rememberAuthState()
    
    // For debugging: always start with login screen
    // TODO: Remove this line after testing
    val startDestination = Routes.LOGIN
    
    // Uncomment this line for production use
    // val startDestination = if (user != null) Routes.HOME else Routes.LOGIN

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }
        composable(Routes.SIGNUP) {
            SignupScreen(navController)
        }
        composable(Routes.HOME) {
            HomeScreen(navController)
        }
        composable(Routes.CATALOG) {
            DesignCatalogScreen(navController)
        }
        composable(
            route = Routes.ESTIMATOR,
            arguments = listOf(navArgument("designId") { 
                type = NavType.StringType 
                nullable = true 
            })
        ) { backStackEntry ->
            val designId = backStackEntry.arguments?.getString("designId")
            MaterialEstimatorScreen(navController, designId)
        }
        composable(
            route = Routes.QUOTE,
            arguments = listOf(navArgument("quoteId") { 
                type = NavType.StringType
                nullable = true 
            })
        ) { backStackEntry ->
            val quoteIdStr = backStackEntry.arguments?.getString("quoteId")
            val quoteId = quoteIdStr?.toIntOrNull()
            PriceQuoteScreen(navController, quoteId)
        }
        composable(Routes.PORTFOLIO) {
            PortfolioScreen(navController)
        }
        composable(Routes.PORTFOLIO_EDIT) {
            EditPortfolioScreen(navController)
        }
    }
}
