package com.daanidev.pythontutorial.helper

import android.content.Context
import com.chaquo.python.Python
import java.io.File

class PythonImageProcessor(private val context: Context) {

    private val module by lazy {
        Python.getInstance().getModule("image_filters")
    }

    fun applyFilter(
        inputPath: String,
        filter: String,
        value: Float? = null
    ): String {

        val outputFile = File(context.cacheDir, "processed_${System.currentTimeMillis()}.jpg")

        val result = if (value != null) {
            module.callAttr(filter, inputPath, outputFile.absolutePath, value)
        } else {
            module.callAttr(filter, inputPath, outputFile.absolutePath)
        }

        return result.toString()
    }

}
