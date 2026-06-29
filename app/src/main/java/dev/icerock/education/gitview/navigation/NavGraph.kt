package dev.icerock.education.gitview.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dev.icerock.education.gitview.ui.auth.AuthScreen
import dev.icerock.education.gitview.ui.details.DetailInfoScreen
import dev.icerock.education.gitview.ui.list.RepositoriesListScreen

object Routes {
    const val AUTH = "auth"
    const val REPOSITORIES = "repositories"
    const val DETAIL = "detail/{ownerName}/{repoName}"

    fun detailRoute(ownerName: String, repoName: String): String {
        return "detail/$ownerName/$repoName"
    }
}

@Composable
fun AppNavGraph(startDestination: String) {
    val navController = rememberNavController()

    val onLogout: () -> Unit = {
        navController.navigate(Routes.AUTH) {
            popUpTo(0) { inclusive = true }
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.AUTH) {
            AuthScreen(
                onSuccess = {
                    navController.navigate(Routes.REPOSITORIES) {
                        popUpTo(Routes.AUTH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.REPOSITORIES) {
            RepositoriesListScreen(
                onRepoClick = { ownerName, repoName ->
                    navController.navigate(
                        Routes.detailRoute(ownerName, repoName)
                    )
                },
                onLogoutClick = onLogout
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("ownerName") { type = NavType.StringType },
                navArgument("repoName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val ownerName = backStackEntry.arguments?.getString("ownerName") ?: ""
            val repoName = backStackEntry.arguments?.getString("repoName") ?: ""

            DetailInfoScreen(
                ownerName = ownerName,
                repoName = repoName,
                onBackClick = { navController.popBackStack() },
                onLogoutClick = onLogout
            )
        }
    }
}