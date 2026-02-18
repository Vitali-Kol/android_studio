package com.example.esimenerakendus1.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.esimenerakendus1.feature_blog.BlogViewModel
import com.example.esimenerakendus1.feature_create.ui.CreateScreen
import com.example.esimenerakendus1.feature_home.ui.HomeScreen
import com.example.esimenerakendus1.feature_profile.ui.ProfileScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    blogViewModel: BlogViewModel
) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.HOME
    ) {

        composable(AppDestinations.HOME) {
            HomeScreen(
                posts = blogViewModel.posts,
                onPostClick = { postID ->
                }
            )
        }

        composable(AppDestinations.CREATE) {
            CreateScreen(
                onSavePost = { title, content ->
                    blogViewModel.addPost(title, content)
                    navController.navigate(AppDestinations.HOME) {
                        launchSingleTop = true
                    }
                }
            ) }

        composable(AppDestinations.PROFILE) {
            ProfileScreen(
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange
            ) }
    }
}
