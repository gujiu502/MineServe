package com.devwithzachary.mineserve.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size

@Composable
internal fun MineServeMark(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Canvas(modifier.background(colors.primaryContainer, MaterialTheme.shapes.small)) {
        val cell = size.minDimension * 0.20f
        val gap = size.minDimension * 0.08f
        val left = (size.width - cell * 2 - gap) / 2
        val top = (size.height - cell * 2 - gap) / 2
        val step = cell + gap
        for (row in 0..1) {
            for (column in 0..1) {
                drawRoundRect(
                    color = colors.onPrimaryContainer,
                    topLeft = Offset(left + column * step, top + row * step),
                    size = Size(cell, cell),
                    cornerRadius = CornerRadius(cell * 0.14f),
                    alpha = if (row == 0 && column == 1) 0.65f else 1f
                )
            }
        }
    }
}
