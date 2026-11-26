package com.example.utslidia149

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.utslidia149.ui.theme.UTSLidia149Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTSLidia149Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DemoSelector(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/** Pemilih untuk mendemokan jawaban soal 1-4 (soal 5 berupa pseudocode). */
@Composable
fun DemoSelector(modifier: Modifier = Modifier) {
    var pilihan by remember { mutableIntStateOf(1) }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(8.dp)
        ) {
            listOf("Soal 1", "Soal 2", "Soal 3", "Soal 4").forEachIndexed { i, label ->
                Button(
                    onClick = { pilihan = i + 1 },
                    modifier = Modifier.padding(end = 8.dp)
                ) { Text(label) }
            }
        }
        when (pilihan) {
            1 -> AppNavigation()
            2 -> ParentScreen()
            3 -> DaftarTugasScreen()
            4 -> MenuUtamaScreen()
        }
    }
}
