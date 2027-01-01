@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.sotnex.fruit.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.viewmodel.SaleViewModel

@Composable
fun SaleScreen(padding: PaddingValues, viewModel: SaleViewModel) {
    val fruits by viewModel.fruits.collectAsState()
    val error by viewModel.lastError.collectAsState()
    val saved by viewModel.lastSaved.collectAsState()

    var expanded by remember { mutableStateOf(false) }
    var selectedFruit by remember { mutableStateOf<Fruit?>(null) }
    var availableStock by remember { mutableDoubleStateOf(0.0) }
    var quantity by remember { mutableStateOf("") }
    var unitPrice by remember { mutableStateOf("") }
    var customerName by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var isCredit by remember { mutableStateOf(false) }

    LaunchedEffect(fruits) {
        if (selectedFruit == null && fruits.isNotEmpty()) selectedFruit = fruits.first()
    }
    LaunchedEffect(selectedFruit) {
        selectedFruit?.let { availableStock = viewModel.stockFor(it.id) }
    }
    LaunchedEffect(saved) {
        if (saved) {
            quantity = ""; unitPrice = ""; note = ""
            selectedFruit?.let { availableStock = viewModel.stockFor(it.id) }
            viewModel.clearSavedFlag()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("ثبت فروش جدید", style = MaterialTheme.typography.titleLarge)

        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
            OutlinedTextField(
                value = selectedFruit?.let { "${it.emoji} ${it.name}" } ?: "انتخاب میوه",
                onValueChange = {},
                readOnly = true,
                label = { Text("میوه") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.fillMaxWidth()
            )
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                fruits.forEach { fruit ->
                    DropdownMenuItem(
                        text = { Text("${fruit.emoji} ${fruit.name}") },
                        onClick = { selectedFruit = fruit; expanded = false }
                    )
                }
            }
        }

        Text("موجودی فعلی: $availableStock کیلوگرم", style = MaterialTheme.typography.bodyMedium)

        OutlinedTextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("مقدار فروش (کیلوگرم)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = unitPrice,
            onValueChange = { unitPrice = it },
            label = { Text("قیمت واحد (تومان)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("نام مشتری (اختیاری)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("یادداشت (اختیاری)") },
            modifier = Modifier.fillMaxWidth()
        )

        Row {
            FilterChip(selected = !isCredit, onClick = { isCredit = false }, label = { Text("نقدی") })
            Spacer(modifier = Modifier.width(8.dp))
            FilterChip(selected = isCredit, onClick = { isCredit = true }, label = { Text("نسیه (بدهی مشتری)") })
        }

        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Button(
            onClick = {
                val fruitId = selectedFruit?.id ?: return@Button
                val qty = quantity.toDoubleOrNull() ?: return@Button
                val price = unitPrice.toDoubleOrNull() ?: return@Button
                viewModel.addSale(fruitId, qty, price, isCredit, customerName, note)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ثبت فروش")
        }
    }
}
