@Composable
fun SaleScreen() {
    var quantity by remember { mutableStateOf(0.0) }
    var unitPrice by remember { mutableStateOf(0L) }
    var total by remember { mutableStateOf(0L) }
    var selectedFruit by remember { mutableStateOf("سیب") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "فروش روزانه", style = MaterialTheme.typography.h6) },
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
                    text = "فروشی انتخاب شده: $selectedFruit",
                    style = MaterialTheme.typography.h5,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Fruit selection chips
                ChipsSelection(
                    options = listOf("سیب", "پرتقال", "موز", "هندوانه", "خربزه", "انگور"),
                    selected = selectedFruit,
                    onSelect = { selectedFruit = it }
                )

                // Quantity and price inputs
                SaleInputFields(
                    quantity = { quantity },
                    unitPrice = { unitPrice },
                    onQuantityChange = { q -> quantity = q; recalculate() },
                    onPriceChange = { p -> unitPrice = p; recalculate() }
                )

                // Live total
                TotalDisplay(total = total)

                // Add button
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { /* Add sale entry */ },
                    style = ButtonStyle(
                        backgroundColor = MaterialTheme.colors.success,
                        contentPadding = PaddingValues(16.dp)
                    )
                ) {
                    Text(
                        text = "ثبت فروش",
                        style = MaterialTheme.typography.button,
                        color = MaterialTheme.colors.onSuccess
                    )
                }
            }
        )
    }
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
fun SaleInputFields(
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
fun TotalDisplay(total: Long) {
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
        }
    }
}

fun formatPrice(price: Long): String {
    // Format with Persian digits and thousand separator
    val formatted = price.toString().replace(".0", "")
    // Add thousand separator
    val parts = formatted.replace("،", "").split("")
    // Simple formatting - in production use proper locale formatting
    return formatted + " تومان"
}