package com.example.campusapp.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

object AppIcons {
    val FolderPlus: ImageVector by lazy {
        outlineIcon(
            name = "FolderPlus",
            paths = listOf(
                "M20 20a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.69-.9L9.6 3.9A2 2 0 0 0 7.93 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z",
                "M12 10v6",
                "M9 13h6"
            )
        )
    }

    val WifiOff: ImageVector by lazy {
        outlineIcon(
            name = "WifiOff",
            paths = listOf(
                "M12 20h0.01",
                "M8.5 16.429a5 5 0 0 1 7 0",
                "M5 12.859a10 10 0 0 1 5.17-2.69",
                "M19 12.859a10 10 0 0 0-2.007-1.523",
                "M2 8.82a15 15 0 0 1 4.177-2.643",
                "M22 8.82a15 15 0 0 0-11.288-3.764",
                "M2 2L22 22"
            )
        )
    }

    private fun outlineIcon(
        name: String,
        paths: List<String>,
        strokeWidth: Float = 1.8f
    ): ImageVector {
        val builder = ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        )
        val strokeColor = SolidColor(Color.Black)
        paths.forEach { pathData ->
            builder.addPath(
                pathData = PathParser().parsePathString(pathData).toNodes(),
                stroke = strokeColor,
                strokeLineWidth = strokeWidth,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            )
        }
        return builder.build()
    }
}
