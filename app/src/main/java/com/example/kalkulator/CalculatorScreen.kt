package com.example.kalkulator

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen(onButtonClick: (String) -> Unit = {}) {
    var display by remember { mutableStateOf("0") }

    fun handleClick(label: String) {
        when (label) {
            "AC" -> display = "0"
            "=" -> {

            }
            else -> {
                display = if (display == "0") label else display + label
            }
        }
        onButtonClick(label)
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(8.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text(
                    text = display,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }


            val rows = listOf(
                listOf("AC", "+/-", "%", "/"),
                listOf("7", "8", "9", "×"),
                listOf("4", "5", "6", "-"),
                listOf("1", "2", "3", "+"),
                listOf("0", ".", "=")
            )

            Column(modifier = Modifier.fillMaxWidth()) {
                for (row in rows) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        if (row.size == 3 && row[0] == "0") {
                            CalculatorButton(
                                label = "0",
                                modifier = Modifier
                                    .weight(2f)
                                    .height(72.dp),
                                onClick = { handleClick("0") }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            CalculatorButton(
                                label = row[1],
                                modifier = Modifier
                                    .weight(1f)
                                    .height(72.dp),
                                onClick = { handleClick(row[1]) }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            CalculatorButton(
                                label = row[2],
                                modifier = Modifier
                                    .weight(1f)
                                    .height(72.dp),
                                onClick = { handleClick(row[2]) },
                                isOperator = true
                            )
                        } else {
                            for (item in row) {
                                CalculatorButton(
                                    label = item,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(64.dp),
                                    onClick = { handleClick(item) },
                                    isOperator = item in listOf("/", "×", "-", "+", "=")
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}
