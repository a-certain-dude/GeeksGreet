package com.quanbis.geeksgreet

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class Course(
    val title: String,
    @DrawableRes val iconId: Int,
    val lightColour: Color,
    val mediumColour: Color,
    val darkColour: Color
)