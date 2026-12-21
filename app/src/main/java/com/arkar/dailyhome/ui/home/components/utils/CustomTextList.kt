package com.arkar.dailyhome.ui.home.components.utils

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.arkar.dailyhome.ui.theme.Primary
import com.arkar.dailyhome.ui.theme.interFamily
import java.util.Locale.getDefault

@Composable
fun BoldPrimaryText(
    modifier : Modifier = Modifier,
    text: String,
    fontSize: TextUnit = 20.sp
) {

    Text(
        modifier = modifier,
        fontFamily = interFamily,
        text = text,
        color = Primary,
        fontSize = fontSize,
        fontWeight = FontWeight.ExtraBold
    )
}

@Composable
fun LightContentText(
    modifier : Modifier = Modifier,
    text: String,
    fontSize: TextUnit = 14.sp
) {
    Text(
        modifier = modifier,
        fontFamily = interFamily,
        fontSize = fontSize,
        fontWeight = FontWeight.Light,
        color = Color.Gray,
        text = text
    )
}

@Composable
fun FeatureText(
    modifier : Modifier = Modifier,
    color: Color = Color.LightGray,
    text : String
) {
    Text(
        modifier = modifier,
        fontFamily = interFamily,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        color = color,
        text = text.uppercase(getDefault())
    )
}