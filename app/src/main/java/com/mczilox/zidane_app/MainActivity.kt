package com.mczilox.zidane_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mczilox.zidane_app.ui.screens.authentication.forgotpassword.ForgotPasswordScreen
import com.mczilox.zidane_app.ui.screens.authentication.login.loginScreen
import com.mczilox.zidane_app.ui.screens.authentication.signup.signup
import com.mczilox.zidane_app.ui.screens.onboarding.OnboardingScreen
import com.mczilox.zidane_app.ui.theme.Zidane_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Zidane_appTheme {
//                loginScreen()
//                signup()
//                ForgotPasswordScreen()
                OnboardingScreen()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Zidane_appTheme {

    }
}