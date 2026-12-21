package com.arkar.dailyhome.ui.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkar.dailyhome.R
import com.arkar.dailyhome.ui.home.components.utils.BoldPrimaryText
import com.arkar.dailyhome.ui.home.components.utils.BreakingNewsText
import com.arkar.dailyhome.ui.home.components.utils.FeatureText
import com.arkar.dailyhome.ui.theme.Primary

@Composable
fun LatestStory(
    contentTitle: String,
    categoryName: String,
    storyPainter: Painter,
    isBreakingNews: Boolean,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (isBreakingNews) {
            BreakingNewsText(
                modifier = Modifier.padding(bottom = 4.dp),
                textColor = Primary
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                BoldPrimaryText(text = contentTitle, fontSize = 15.sp)
                FeatureText(text = categoryName, color = Color(0xFF8C9BAE))
            }

            Image(
                painter = storyPainter,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 90.dp, height = 70.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LatestStoryPreview() {
    LatestStory(
        "How AI is transforming everyday creativity",
        "TECHNOLOGY",
        painterResource(R.drawable.story_one_image),
        true
    )
}