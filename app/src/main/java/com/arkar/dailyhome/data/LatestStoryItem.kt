package com.arkar.dailyhome.data

import androidx.annotation.DrawableRes

data class LatestStoryItem(
    val contentTitle: String,
    val categoryName: String,
    @DrawableRes val imageRes: Int,
    val isBreakingNews: Boolean
)
