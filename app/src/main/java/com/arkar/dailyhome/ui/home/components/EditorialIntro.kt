package com.arkar.dailyhome.ui.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arkar.dailyhome.ui.home.components.utils.BoldPrimaryText
import com.arkar.dailyhome.ui.home.components.utils.LightContentText

@Composable
fun EditorialIntro(
    title: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Top
    ) {
        BoldPrimaryText(
            modifier = Modifier.padding(bottom = 6.dp),
            text = title,
            fontSize = 26.sp
        )

        LightContentText(
            text = content,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun IntroPreview() {
    EditorialIntro(
        title = "The world, in focus.",
        content = "Clear perspectives on what matters today."
    )
}