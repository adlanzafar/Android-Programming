package com.example.latihan1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TampilanTeksMahasiswa()
        }
    }
}

@Composable
fun TampilanTeksMahasiswa() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Adlan Zafar Shidiq",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Jurusan: Manajemen Informatika",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Universitas: STMIK Mardira Indonesia"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTampilanTeksMahasiswa() {
    TampilanTeksMahasiswa()
}
