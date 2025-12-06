package com.hypaintbrush.app.view.canvas.extensions

import android.graphics.Bitmap
import com.hypaintbrush.app.view.canvas.VectorFloodFiller
import com.hypaintbrush.app.view.canvas.models.MyPath

fun Bitmap.vectorFloodFill(color: Int, x: Int, y: Int, tolerance: Int): MyPath {
    val floodFiller = VectorFloodFiller(this).apply {
        fillColor = color
        this.tolerance = tolerance
    }

    floodFiller.floodFill(x, y)
    return floodFiller.path
}
