package com.example.counterapplication

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColor
import com.example.counterapplication.ui.theme.CounterApplicationTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.time.delay
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CounterScreen(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CounterScreen(modifier: Modifier = Modifier, name: String) {
    // Состояния
    var count by remember { mutableStateOf(0) }
    var backgroundColor by remember { mutableStateOf(Color.White) }

    // Область для корутин (таймеров)
    val scope = rememberCoroutineScope()

    // Интерфейс
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),   // фон следит за состоянием
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Нажатий: $count",
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )

        Button(onClick = {

            count++  // увеличение счетчика

            // Если каждое пятое нажатие...
            if (count % 5 == 0) {
                backgroundColor =  Color(
                    Random.nextInt(256),
                    Random.nextInt(256),
                    Random.nextInt(256))   // жёлтый фон

                // Запуск корутины: подождать 0.5 секунды и вернуть белый фон
                scope.launch {
                    delay(500)
                    backgroundColor = Color.White
                }
            }
        }) {
            Text("Нажми меня!")
        }
    }
}
