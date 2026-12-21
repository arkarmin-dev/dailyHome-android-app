package com.arkar.dailyhome.ui.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkar.dailyhome.R
import com.arkar.dailyhome.ui.theme.Primary
import com.arkar.dailyhome.ui.theme.Secondary
import com.arkar.dailyhome.ui.theme.interFamily

@Composable
fun TopNavBar(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Text(
                fontFamily = interFamily,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Primary,
                text = "daily"
            )

            Text(
                fontFamily = interFamily,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Secondary,
                text = "home"
            )
        }

        Icon(
            painter = painterResource(R.drawable.baseline_search_24),
            contentDescription = "search button",
            tint = Primary,
            modifier = Modifier.clickable(onClick = {})
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TopNavBarPreview() {
    TopNavBar()
}

