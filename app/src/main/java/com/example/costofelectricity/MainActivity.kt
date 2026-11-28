

package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.math.ceil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ElectricityApp()
        }
    }
}

@Composable
fun ElectricityApp() {

    var consumption by remember { mutableStateOf("1000") }
    var price by remember { mutableFloatStateOf(0.25f) }
    var vat10 by remember { mutableStateOf(false) }

    // Round price up to two decimals
    val roundedPrice = ceil(price * 100) / 100

    // VAT percentage
    val vat = if (vat10) 10 else 24

    // Calculate payment
    val kwh = consumption.toFloatOrNull() ?: 0f
    val cost = kwh * roundedPrice
    val payment = cost + (cost * vat / 100)

    val backgroundColor = Color(0xFFF8F8FF)
    val resultColor = Color(0xFF4B5FA5)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(4.dp)
    ) {

        // Title
        Text(
            text = "Cost of electricity",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Consumption input
        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = {
                Text("Consumption in kWh")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Price text
        Text(
            text = "Price/kWh ${"%.2f".format(java.util.Locale.US, roundedPrice)}"
        )

        // Price slider
        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..1f,
            modifier = Modifier.fillMaxWidth()
        )

        // VAT checkbox
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = vat10,
                onCheckedChange = { vat10 = it }
            )

            Text(text = "VAT 10%")
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Result
        Surface(
            modifier = Modifier.align(Alignment.CenterHorizontally),
            color = resultColor
        ) {
            Text(
                text = "${"%.0f".format(java.util.Locale.US, payment)}€",
                color = Color.White,
                modifier = Modifier.padding(
                    horizontal = 8.dp,
                    vertical = 6.dp
                )
            )
        }
    }
}
