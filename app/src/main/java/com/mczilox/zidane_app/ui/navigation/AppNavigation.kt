package com.mczilox.zidane_app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mczilox.zidane_app.ui.screens.authentication.forgotpassword.ForgotPasswordScreen
import com.mczilox.zidane_app.ui.screens.authentication.login.LoginScreen
import com.mczilox.zidane_app.ui.screens.authentication.signup.RegisterScreen
import com.mczilox.zidane_app.ui.screens.onboarding.OnboardingScreen


@Composable
fun AppNavigationHost(navController: NavHostController, modifier: Modifier){
    NavHost(
        navController = navController,
        startDestination = ROUTES.Onboarding.name
    ){
        composable(ROUTES.Onboarding.name) {
            OnboardingScreen(navController,modifier)
        }

        composable(ROUTES.Login.name) {
            LoginScreen(navController,modifier)
        }

        composable(ROUTES.ForgotPassword.name) {
            ForgotPasswordScreen(navController,modifier)
        }

        composable(ROUTES.Register.name) {
            RegisterScreen(navController,modifier)
        }
    }

}