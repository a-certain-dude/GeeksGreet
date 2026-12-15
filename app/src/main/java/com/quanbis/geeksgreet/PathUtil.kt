package com.quanbis.geeksgreet

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import kotlin.math.abs

fun Path.standardFromTo(from: Offset, to: Offset) {
    // TODO: pass correct code, this is outdated 
    quadraticBezierTo(
        from.x,
        from.y,
        abs(from.x + to.x) / 2f,
        abs(from.y + to.y) / 2f
    )
}