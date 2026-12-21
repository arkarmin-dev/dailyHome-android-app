package com.arkar.dailyhome.ui.home.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkar.dailyhome.R
import com.arkar.dailyhome.data.LatestStoryItem
import com.arkar.dailyhome.ui.home.components.utils.BoldPrimaryText

@Composable
fun LatestStoryList(
    stories: List<LatestStoryItem>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        BoldPrimaryText(
            modifier = Modifier.padding(bottom = 12.dp),
            text = "Latest stories",
            fontSize = 20.sp
        )

        stories.forEachIndexed { index, item ->
            LatestStory(
                contentTitle = item.contentTitle,
                categoryName = item.categoryName,
                storyPainter = painterResource(item.imageRes),
                isBreakingNews = item.isBreakingNews
            )

            if (index < stories.lastIndex) {
                HorizontalDivider(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    color = Color(0xFFE2E8F0)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LatestStoryListPreview() {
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
    LatestStoryList(latestStoriesList)
}