package com.mczilox.zidane_app.ui.screens.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.mczilox.zidane_app.ui.navigation.ROUTES
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(navController: NavHostController,modifier: Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {

        Text(
            text = "Onboarding SCREEN!!!"
        )
        AsyncImage(
            model = "https://images.pexels.com/photos/33803115/pexels-photo-33803115.jpeg?_gl=1*1ko9eal*_ga*NjAwMjcyMTkxLjE3Njk0MjkzODM.*_ga_8JE65Q40S6*czE3NzY0MzExMTkkbzUkZzEkdDE3NzY0MzI1NTYkajUwJGwwJGgw",
            contentDescription = null,

            )
        OutlinedButton(
            onClick = {
                navController.navigate(ROUTES.Register.name)
            }
        ) {
            Text(
                text = "Get started(Register page)"
            )
        }
    }

}
