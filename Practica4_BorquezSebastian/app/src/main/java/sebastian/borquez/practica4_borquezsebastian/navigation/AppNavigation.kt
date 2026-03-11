package sebastian.borquez.practica4_borquezsebastian.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import sebastian.borquez.practica4_borquezsebastian.ui.screens.DetailsScreen
import sebastian.borquez.practica4_borquezsebastian.ui.screens.FilmsScreen
import sebastian.borquez.practica4_borquezsebastian.ui.screens.LoginScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LOGIN_SCREEN) {
        composable(Routes.LOGIN_SCREEN) {
            LoginScreen(onLogginSuccess = { navController.navigate(Routes.FILMS_SCREEN) })
        }

        composable(Routes.FILMS_SCREEN) {
            FilmsScreen(onFilmClick = { filmId ->
                navController.navigate("${Routes.DETAILS_SCREEN}/$filmId")
            })
        }

        composable(
            route = "${Routes.DETAILS_SCREEN}/{filmId}",
            arguments = listOf(navArgument("filmId") { type = NavType.IntType })
        ) { backStackEntry ->
            val filmId = backStackEntry.arguments?.getInt("filmId") ?: 0
            DetailsScreen(
                filmId = filmId,
                onBackClick = { navController.popBackStack() } // Acción para el botón de retroceso
            )
        }
    }
}

object Routes{
    const val LOGIN_SCREEN = "login"
    const val FILMS_SCREEN = "list"
    const val DETAILS_SCREEN = "details"
}