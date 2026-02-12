package com.daanidev.pythontutorial.ui.screens

import com.daanidev.pythontutorial.helper.PythonImageProcessor
import com.daanidev.pythontutorial.utils.CommonUtils.copyUriToFile
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ImageFilterScreen(modifier: Modifier) {
    val context = LocalContext.current
    val processor = remember { PythonImageProcessor(context) }

    var imagePath by remember { mutableStateOf<String?>(null) }
    var processedPath by remember { mutableStateOf<String?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val file = copyUriToFile(context, it)
            imagePath = file.absolutePath
            processedPath = null
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Button(onClick = { launcher.launch("image/*") }) {
            Text("Pick Image")
        }

        Spacer(modifier = Modifier.height(16.dp))

        processedPath?.let {
            Image(
                bitmap = BitmapFactory.decodeFile(it).asImageBitmap(),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth()
            )
        } ?: imagePath?.let {
            Image(
                bitmap = BitmapFactory.decodeFile(it).asImageBitmap(),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        imagePath?.let { path ->
            FilterControls(path, processor) { processedPath = it }
        }
    }
}

@Composable
fun FilterControls(
    imagePath: String,
    processor: PythonImageProcessor,
    onImageProcessed: (String) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("grayscale") }
    var sliderValue by remember { mutableFloatStateOf(1f) }
    var isProcessing by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    fun applyFilter() {
        scope.launch(Dispatchers.Default) {
            isProcessing = true
            val result = processor.applyFilter(imagePath, selectedFilter, sliderValue)
            withContext(Dispatchers.Main) {
                onImageProcessed(result)
                isProcessing = false
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Text("Filter")

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip("Grayscale", "grayscale", selectedFilter) {
                selectedFilter = it
                sliderValue = 1f
                applyFilter()
            }
            FilterChip("Blur", "blur", selectedFilter) {
                selectedFilter = it;
                sliderValue = 1f;
                applyFilter()
            }
            FilterChip("Brightness", "brighten", selectedFilter) {
                selectedFilter = it;
                sliderValue = 1f;
                applyFilter()
            }
            FilterChip("Sharpen", "sharpen", selectedFilter) {
                selectedFilter = it;
                sliderValue = 1f;
                applyFilter()
            }
            FilterChip("Rotate", "rotate", selectedFilter) {
                selectedFilter = it;
                sliderValue = 0f;
                applyFilter()
            }
        }

        val range = when (selectedFilter) {
            "blur" -> 0f..10f
            "brighten" -> 0.5f..2f
            "sharpen" -> 0f..3f
            "rotate" -> -180f..180f
            "grayscale" -> 0f..1f
            else -> 0f..1f
        }

        Text(
            when (selectedFilter) {
                "rotate" -> "Angle: ${sliderValue.toInt()}°"
                else -> "Intensity: ${"%.2f".format(sliderValue)}"
            }
        )

        Slider(
            value = sliderValue,
            onValueChange = {
                sliderValue = it
                applyFilter()
            },
            valueRange = range
        )

        if (isProcessing) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun FilterChip(
    label: String,
    value: String,
    selected: String,
    onSelect: (String) -> Unit
) {
    Button(
        onClick = { onSelect(value) },
        enabled = selected != value
    ) {
        Text(label)
    }
}
