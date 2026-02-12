package com.daanidev.pythontutorial

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import com.daanidev.pythontutorial.ui.screens.ImageFilterScreen
import com.daanidev.pythontutorial.ui.theme.PythonTutorialTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (!Python.isStarted()) {
            Python.start(AndroidPlatform(this))
        }
        setContent {
            PythonTutorialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   // GraphContainer(modifier = Modifier.padding(innerPadding))
                    ImageFilterScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun GraphContainer(modifier: Modifier) {
    val mContext = LocalContext.current
    var linePath by remember { mutableStateOf("") }
    var barPath by remember { mutableStateOf("") }
    var piePath by remember { mutableStateOf("") }
    var scatterPath by remember { mutableStateOf("") }
    var histogram by remember {mutableStateOf("")}


    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val py = Python.getInstance()
            val graphs = py.getModule("graphs")
            graphs.callAttr(
                "set_base_dir",
                mContext.filesDir.absolutePath
            )
            linePath = graphs.callAttr("line_graph").toString()
            barPath = graphs.callAttr("bar_chart").toString()
            piePath = graphs.callAttr("pie_chart").toString()
            scatterPath = graphs.callAttr("scatter_plot").toString()
            histogram = graphs.callAttr("histogram").toString()
        }
    }

    if (linePath.isNotEmpty()) {
        GraphScreen(
            modifier = modifier,
            linePath = linePath,
            barPath = barPath,
            piePath = piePath,
            scatterPath = scatterPath,
            histogramPath = histogram
        )
    }
}

@Composable
fun GraphScreen(
    modifier: Modifier,
    linePath: String,
    barPath: String,
    piePath: String,
    scatterPath: String,
    histogramPath: String
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        GraphImage("Line Graph", linePath)
        GraphImage("Bar Chart", barPath)
        GraphImage("Pie Chart", piePath)
        GraphImage("Scatter Plot", scatterPath)
        GraphImage("Histogram", histogramPath)
    }
}


@Composable
fun GraphImage(
    title: String,
    imagePath: String
) {
    val bitmap = remember(imagePath) {
        BitmapFactory.decodeFile(imagePath)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            bitmap?.let {
                Image(
                    bitmap = it.asImageBitmap(),
                    contentDescription = title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                )
            }
        }
    }
}
