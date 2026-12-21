package com.arkar.dailyhome.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.arkar.dailyhome.R
import com.arkar.dailyhome.data.LatestStoryItem
import com.arkar.dailyhome.ui.home.components.EditorialIntro
import com.arkar.dailyhome.ui.home.components.FooterNavBar
import com.arkar.dailyhome.ui.home.components.LatestStoryList
import com.arkar.dailyhome.ui.home.components.TopNavBar
import com.arkar.dailyhome.ui.home.components.TopStory
import com.arkar.dailyhome.ui.theme.DailyHomeTheme
import com.arkar.dailyhome.ui.theme.MainBackground

@Composable
fun HomeScreen(viewDetail: () -> Unit = {}) {
    val latestStoriesList = listOf(
        LatestStoryItem(
            "How AI is transforming everyday creativity",
            "TECHNOLOGY",
            R.drawable.story_one_image,
            false
        ),
        LatestStoryItem(
            "The clean energy breakthrough to watch",
            "SCIENCE",
            R.drawable.story_two_image,
            true
        )
    )

    Scaffold(
        topBar = {
            TopNavBar()
        },
        bottomBar = {
            FooterNavBar()
        },
        containerColor = MainBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            EditorialIntro(
                title = "The world, in focus.",
                content = "Clear perspectives on what matters today."
            )

            TopStory(
                topStoryPainter = painterResource(R.drawable.top_story),
                contentTitle = "The cities reimagining how we live, work and connect",
                contentText = "How bold urban ideas are creating a more human future.",
                categoryName = "WORLD",
                durationText = "6 MIN READ",
                onStoryClick = viewDetail
            )

            LatestStoryList(stories = latestStoriesList)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    DailyHomeTheme {
        HomeScreen()
    }
}
