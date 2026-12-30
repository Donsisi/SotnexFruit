@Composable
fun AnalyticsScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "آمار و تحلیل", style = MaterialTheme.typography.h6) },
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
                // Daily Revenue Section
                SectionHeader(title = " entrants (پیشرفت روزانه)")

                // Revenue chart placeholder
                RevenueChartPlaceholder()

                // Expense breakdown
                SectionHeader(title = " هزینه‌های تقسیم‌بندی شده")

                ExpenseBreakdown()

                // Profit summary
                ProfitSummary()
            }
        )
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.h5,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}

@Composable
fun RevenueChartPlaceholder() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon = Icons.Default.TrendingUp,
                contentDescription = "آرایش گرáf",
                tint = MaterialTheme.colorScheme.primary,
                width = 48.dp,
                height = 48.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = " entrants درآمد",
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "ارتباط گرافیک درآمد روزانه",
                style = MaterialTheme.typography.body2,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ExpenseBreakdown() {
    var fuel by remember { mutableStateOf(0L) }
    var marketFees by remember { mutableStateOf(0L) }
    var transport by remember { mutableStateOf(0L) }

    FlowLayout(
        modifier = Modifier.padding(4.dp),
        verticalArrangement = Arrangement.spaceEvenly,
        horizontalArrangement = Arrangement.spaceEvenly
    ) {
        ExpenseChip(label = "سوخت", amount = fuel, color = MaterialTheme.colors.error)
        ExpenseChip(label = "میزان بازار", amount = marketFees, color = MaterialTheme.colors.warning)
        ExpenseChip(label = "حمل و حملی", amount = transport, color = MaterialTheme.colors.primary)
    }
}

@Composable
fun ExpenseChip(label: String, amount: Long, color: MaterialColor) {
    Chip(
        selected = false,
        label = { Text(text = "$label: ${formatPrice(amount)}") },
        modifier = Modifier.padding(2.dp),
        backgroundColor = color.copy(alpha = 0.1f),
        tint = color
    )
}

@Composable
fun ProfitSummary() {
    // Calculate profit: revenue - expenses
    // In a real app, these would come from the database
    val totalRevenue = 500000L // placeholder
    val totalExpenses = 200000L // placeholder
    val profit = totalRevenue - totalExpenses

    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "خلاصه سود",
                style = MaterialTheme.typography.h5,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = " entrants: ${formatPrice(totalRevenue)}",
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = " هزینه‌ها: ${formatPrice(totalExpenses)}",
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = " سود ناخالص: ${formatPrice(profit)}",
                style = MaterialTheme.typography.h4,
                color = if (profit >= 0) MaterialTheme.colors.success else MaterialTheme.colors.error
            )
        }
    }
}

fun formatPrice(price: Long): String {
    val formatted = price.toString().replace(".0", "")
    val parts = formatted.replace("،", "").split("")
    return formatted + " تومان"
}