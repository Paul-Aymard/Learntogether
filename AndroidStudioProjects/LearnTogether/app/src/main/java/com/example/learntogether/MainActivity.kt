package com.example.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogether.ui.theme.LearnTogetherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogetherTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LearnTogether(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LearnTogether(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        LearnTogetherImage(modifier = Modifier.fillMaxWidth())
        LearnTogetherFirst()
        LearnTogetherSecond()
        LearnTogetherThird()
    }
}

@Composable
fun LearnTogetherImage(modifier: Modifier) {
    val image = painterResource(id = R.drawable.bg_compose_background) //
    Image(
        painter = image,
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.FillWidth
    )
}

@Composable
fun LearnTogetherFirst() {
    Text(
        text = "Jetpack Compose tutorial\n",
        fontSize = 24.sp,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun LearnTogetherSecond() {
    Text(
        text = "Jetpack Compose is a modern toolkit for building native Android UI. " +
                "It simplifies and accelerates UI development on Android with less code, " +
                "powerful tools, and intuitive Kotlin APIs.",
        textAlign = TextAlign.Justify,
        modifier = Modifier.padding(16.dp, 0.dp),
    )
}

@Composable
fun LearnTogetherThird() {
    Text(
        text = "You call Compose functions to say what elements you want and the Compose\n" +
                "compiler does the rest. Compose is built around Composable functions. These\n" +
                "functions let you define your app's UI programmatically because they let you\n" +
                "describe how it should look and provide data dependencies, rather than focus\n" +
                "on the process of the UI's construction, such as initializing an element and\n" +
                "then attaching it to a parent. To create a Composable function, you add the\n" +
                "@Composable annotation to the function name.",
        textAlign = TextAlign.Justify,
        modifier = Modifier.padding(16.dp),
    )
}

@Preview(showBackground = true)
@Composable
fun LearnTogetherPreview() {
    LearnTogetherTheme {
        LearnTogether()
    }
}
