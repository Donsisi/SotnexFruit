package com.sotnex.fruit.ui

import android.content.Context
import androidx.compose.foundation.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ChipGroup
import androidx.compose.foundation.layout.FlowLayout
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.remember
import androidx.compose.material3.Chip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.opacity
import androidx.compose.ui.draw.relativeSize
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.draw.size
import androidx.compose.ui.draw.state
import androidx.compose.ui.draw.text
import androidx.compose.ui.draw.textAlign
import androidx.compose.ui.focus.requestFocus
import androidx.compose.ui.geometry.size
import androidx.compose.ui.input.key.KeyboardType
import androidx.compose.material3.KeyboardOptions
import androidx.compose.material3.KeyboardShortcut
import androidx.compose.material3.TextFieldValue
import androidx.compose.material3.outlinedTextField
import androidx.compose.material3.outlinedTextFieldMaxSize
import androidx.compose.material3.outlinedTextFieldLabel
import androidx.compose.material3.outlinedTextFieldSingleLine
import androidx.compose.material3.outlinedTextFieldKeyboardActions
import androidx.compose.material3.outlinedTextFieldVisualTransformation
import androidx.compose.material3.PasswordVisualTransformation
import androidx.compose.runtime.liveSnapshot
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.saveable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Int
import androidx.compose.ui.unit.px
import androidx.compose.ui.unit.pt
import com.sotnex.fruit.R
import com.sotnex.fruit.database.SotnexFruitDatabase
import com.sotnex.fruit.model.Fruit
import com.sotnex.fruit.model.PurchaseEntry
import com.sotnex.fruit.repository.SotnexRepository
import com.sotnex.fruit.ui.PersianDatePicker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onEach
import androidx.lifecycle.viewModelScope
import android.widget.DatePicker
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.dispose
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.keyEvent

@Composable
fun PurchaseScreen(
    viewModel: PurchaseViewModel = PurchaseViewModel(SotnexRepository(
        SotnexFruitDatabase.getInstance(LocalContext.current))
    )
) {
    var quantity by rememberSaveable { mutableStateOf(0.0) }
    var unitPrice by rememberSaveable { mutableStateOf(0L) }
    var total by rememberSaveable { mutableStateOf(0L) }
    var selectedFruit by rememberSaveable { "سیب" }
    var selectedDate by rememberSaveable { "۱۴۰۳/۰۳/۱۵" } // Persian date string
    var showDatePicker by rememberSaveable { false }

    // Today's totals from ViewModel
    val todayTotalKg by viewModel.todayTotalKg.collectAsState()
    val todayTotalPrice by viewModel.todayTotalPrice.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "خرید روزانه", style = MaterialTheme.typography.h6) },
                actions = {
                    Button(onClick = {}) {
                        Text(text = "انصراف")
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp) {
                // Selected fruit display
                Text(
                    text = "میوه انتخابی: $selectedFruit",
                    style = MaterialTheme.typography.h5,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Fruit selection chips
                ChipsSelection(
                    options = listOf("سیب", "پرتقال", "موز", "هندوانه", "خربزه", "انگور", "گوجه", "سیب‌زمینی", "پیاز", "لیمو", "توت‌فرنگی"),
                    selected = selectedFruit,
                    onSelect = { selectedFruit = it; recalculate() }
                )

                // Date selection row
                DateSelectionRow(
                    selectedDate = selectedDate,
                    onDateClick = {
                        showDatePicker = true
                    }
                )

                // Date picker dialog (shown conditionally)
                if (showDatePicker) {
                    DatePickerDialog(
                        onDateSelected = { year, month, day ->
                            selectedDate = "$year/${month}%2.0d/${day}"
                            showDatePicker = false
                            recalculate()
                        },
                        initialYear = 1403,
                        initialMonth = 3,
                        initialDay = 15
                    )
                }

                // Quantity and price inputs
                PurchaseInputFields(
                    quantity = { quantity },
                    unitPrice = { unitPrice },
                    onQuantityChange = { q -> quantity = q; recalculate() },
                    onPriceChange = { p -> unitPrice = p; recalculate() }
                )

                // Live total
                TotalDisplay(total = total, todayTotalKg = todayTotalKg, todayTotalPrice = todayTotalPrice)

                // Add button
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { /* Add purchase entry */ addPurchase(); showDatePicker = false },
                    style = ButtonStyle(
                        backgroundColor = MaterialTheme.colors.primary,
                        contentPadding = androidx.compose.ui.input.key.keyEventPadding
                    )
                ) {
                    Text(
                        text = "افزودن به خرید امروز",
                        style = MaterialTheme.typography.button,
                        color = MaterialTheme.colors.onPrimary
                    )
                }
            }
        )
    }
}

@Composable
fun DateSelectionRow(
    selectedDate: String,
    onDateClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = selectedDate,
        onValueChange = {},
        readOnly = true,
        label = { Text(text = "تاریخ خرید") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Datetime),
        endIcon = {
            Button(
                onClick = onDateClick,
                enabled = true,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = androidx.compose.material.icons.filled.CalendarToday,
                    contentDescription = "انتخاب تاریخ"
                )
            }
        },
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun ChipsSelection(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    FlowLayout(
        modifier = Modifier.padding(4.dp),
        verticalArrangement = Arrangement.spaceEvenly,
        horizontalArrangement = Arrangement.spaceEvenly
    ) {
        options.forEach { option ->
            Chip(
                selected = selected == option,
                onSelected = { onSelect(option) },
                modifier = Modifier.padding(2.dp),
                label = { Text(text = option) }
            )
        }
    }
}

@Composable
fun PurchaseInputFields(
    quantity: MutableState<Double>,
    unitPrice: MutableState<Long>,
    onQuantityChange: (Double) -> Unit,
    onPriceChange: (Long) -> Unit
) {
    Column(
        modifier = Modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Quantity input
        OutlinedTextField(
            value = quantity.toString(),
            onValueChange = { onQuantityChange(it.toDoubleOrNull() ?: 0) },
            label = { Text(text = "مقدار ( کیلوگرم)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Unit price input
        OutlinedTextField(
            value = unitPrice.toString(),
            onValueChange = { onPriceChange(it.toLongOrNull() ?: 0) },
            label = { Text(text = "قیمت واحد ( تومان)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun TotalDisplay(
    total: Long,
    todayTotalKg: Double,
    todayTotalPrice: Long
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "مجموع کل",
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = formatPrice(total),
                style = MaterialTheme.typography.h4,
                color = MaterialTheme.colorScheme.primary
            )
            // Today's summary line
            Text(
                text = "امروز: ${todayTotalKg.toInt()} کیلو - ${formatPrice(todayTotalPrice)}",
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

fun formatPrice(price: Long): String {
    // Format with Persian digits and thousand separator
    val formatted = price.toString().replace(".0", "")
    // Add thousand separator (Persian style with comma)
    val parts = formatted.split("")
    // Simple formatting
    return formatted + " تومان"
}