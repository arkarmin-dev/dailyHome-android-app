package com.arkar.dailyhome.ui.home.components

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import com.arkar.dailyhome.ui.home.components.utils.LightContentText
import com.arkar.dailyhome.ui.theme.Secondary

@Composable
fun TopStory(
    topStoryPainter: Painter,
    contentTitle: String,
    contentText: String,
    categoryName: String,
    durationText: String,
    modifier: Modifier = Modifier,
    onStoryClick: () -> Unit = {},
) {
    Column(modifier = modifier) {
        BoldPrimaryText(
            modifier = Modifier.padding(bottom = 12.dp),
            text = "Top story",
            fontSize = 20.sp,
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .clickable(onClick = onStoryClick)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp)),
            ) {
                Image(
                    painter = topStoryPainter,
                    contentScale = ContentScale.Crop,
                    contentDescription = null,
                    modifier = Modifier.matchParentSize(),
                )

                BreakingNewsText(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    textColor = Color.White,
                )
            }

            BoldPrimaryText(
                modifier = Modifier.fillMaxWidth(),
                text = contentTitle,
                fontSize = 18.sp,
            )

            LightContentText(
                text = contentText,
                fontSize = 14.sp,
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FeatureText(text = categoryName, color = Secondary)

                Box(
                    Modifier
                        .size(3.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray),
                )

                FeatureText(text = durationText, color = Color.Gray)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TopStoryPreview() {
    TopStory(
        topStoryPainter = painterResource(R.drawable.top_story),
        contentTitle = "The cities reimagining how we live, work and connect",
        contentText = "How bold urban ideas are creating a more human future.",
        categoryName = "WORLD",
        durationText = "6 MIN READ",
    )
}