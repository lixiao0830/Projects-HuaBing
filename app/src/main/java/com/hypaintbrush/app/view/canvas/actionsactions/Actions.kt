package com.hypaintbrush.app.view.canvas.actionsactions

import android.graphics.Path
import java.io.Serializable
import java.io.Writer

interface Actions : Serializable {
    fun perform(path: Path)

    fun perform(writer: Writer)
}
