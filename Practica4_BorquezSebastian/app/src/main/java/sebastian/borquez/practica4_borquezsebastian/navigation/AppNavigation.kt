package sebastian.borquez.practica4_borquezsebastian.navigation

import androidx.compose.runtime.Composable


@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    navHost(navController, startDestination = Routes.LOGIN_SCREEN) {
        composable(Routes.LOGIN_SCREEN) {
            LoginScreen (onLogginSuccess = { navController.navigate(Routes.FILMS_SCREEN) })
        }
        composable(Routes.FILMS_SCREEN) {
            FilmsScreen()
        }
    }
}

object Routes{
    const val LOGIN_SCREEN = "login"
    const val FILMS_SCREEN = "list"
}