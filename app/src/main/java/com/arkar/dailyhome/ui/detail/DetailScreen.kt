package com.arkar.dailyhome.ui.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkar.dailyhome.R
import com.arkar.dailyhome.ui.home.components.utils.BreakingNewsText
import com.arkar.dailyhome.ui.theme.DailyHomeTheme
import com.arkar.dailyhome.ui.theme.MainBackground
import com.arkar.dailyhome.ui.theme.Primary
import com.arkar.dailyhome.ui.theme.Secondary
import com.arkar.dailyhome.ui.theme.interFamily

@Composable
fun DetailScreen(
    imageRes: Int = R.drawable.top_story,
    title: String = "The cities reimagining how we live, work and connect",
    content: String = "Cities around the world are exploring new ways to create smarter, greener, and more connected communities. From sustainable buildings to advanced public transportation, urban innovation is transforming how people live and work. Experts believe these developments could improve everyday life while addressing environmental challenges.",
    isBreakingNews: Boolean = true,
    onBackClick: () -> Unit = {},
    onBookmarkClick: () -> Unit = {},
) {
    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_left),
                    contentDescription = "Back",
                    tint = Secondary,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable(onClick = onBackClick),
                )
            }
        },
        containerColor = MainBackground,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(20.dp)),
            ) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize(),
                )

                if (isBreakingNews) {
                    BreakingNewsText(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(12.dp),
                        textColor = Color.White,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = title,
                    fontFamily = interFamily,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Primary,
                    lineHeight = 28.sp,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 16.dp),
                )

                Icon(
                    painter = painterResource(R.drawable.bookmark),
                    contentDescription = "Bookmark",
                    tint = Secondary,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable(onClick = onBookmarkClick),
                )
            }

            Text(
                text = content,
                fontFamily = interFamily,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF8C9BAE),
                lineHeight = 24.sp,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    DailyHomeTheme {
        DetailScreen(
            imageRes= R.drawable.top_story,
        title = "The cities reimagining how we live, work and connect",
        content = "Cities around the world are exploring new ways to create smarter, greener, and more connected communities. From sustainable buildings to advanced public transportation, urban innovation is transforming how people live and work. Experts believe these developments could improve everyday life while addressing environmental challenges.",
        isBreakingNews= true
        )
    }
}
