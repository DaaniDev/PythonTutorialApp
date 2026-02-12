package com.daanidev.pythontutorial.utils

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object CommonUtils {

    fun copyUriToFile(context: Context, uri: Uri): File {
        val inputStream = context.contentResolver.openInputStream(uri)!!
        val file = File(context.cacheDir, "input_${System.currentTimeMillis()}.jpg")

        val outputStream = FileOutputStream(file)
        inputStream.copyTo(outputStream)

        inputStream.close()
        outputStream.close()

        return file
    }

}