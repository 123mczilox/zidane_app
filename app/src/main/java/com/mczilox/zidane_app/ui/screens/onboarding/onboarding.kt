package com.mczilox.zidane_app.ui.screens.onboarding

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(){

    // Display 10 items
    val pagerState = rememberPagerState(pageCount = {
        10
    })
    HorizontalPager(state = pagerState) { page ->
        // Our page content
        AsyncImage(
            model = "https://images.pexels.com/photos/36903264/pexels-photo-36903264.jpeg?_gl=1*pujpfq*_ga*NjAwMjcyMTkxLjE3Njk0MjkzODM.*_ga_8JE65Q40S6*czE3NzY0MzExMTkkbzUkZzEkdDE3NzY0MzIyNjEkajU5JGwwJGgw",
            contentDescription = null,

            )
        AsyncImage(
            model = "https://images.pexels.com/photos/34071165/pexels-photo-34071165.jpeg?_gl=1*8gqrq6*_ga*NjAwMjcyMTkxLjE3Njk0MjkzODM.*_ga_8JE65Q40S6*czE3NzY0MzExMTkkbzUkZzEkdDE3NzY0MzEyMjUkajQ0JGwwJGgw",
            contentDescription = null,

            )
        AsyncImage(
            model = "https://images.pexels.com/photos/33803115/pexels-photo-33803115.jpeg?_gl=1*1ko9eal*_ga*NjAwMjcyMTkxLjE3Njk0MjkzODM.*_ga_8JE65Q40S6*czE3NzY0MzExMTkkbzUkZzEkdDE3NzY0MzI1NTYkajUwJGwwJGgw",
            contentDescription = null,

            )
        Text(
            text = "Page: $page",
            modifier = Modifier.fillMaxWidth()
        )
    }


// scroll to page
    val coroutineScope = rememberCoroutineScope()
    Button(onClick = {
        coroutineScope.launch {
            // Call scroll to on pagerState
            pagerState.scrollToPage(5)
        }
    }) {
        Text("Jump to Page 5")
    }



}