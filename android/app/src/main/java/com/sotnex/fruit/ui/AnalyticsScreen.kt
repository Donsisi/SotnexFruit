@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.sotnex.fruit.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sotnex.fruit.util.JalaliDate
import com.sotnex.fruit.viewmodel.AnalyticsPeriod
import com.sotnex.fruit.viewmodel.AnalyticsViewModel
import com.sotnex.fruit.viewmodel.ExpenseViewModel

@Composable
fun AnalyticsScreen(
    padding: PaddingValues,
    analyticsViewModel: AnalyticsViewModel,
    expenseViewModel: ExpenseViewModel
) {
    val period by analyticsViewModel.period.collectAsState()
    val report by analyticsViewModel.report.collectAsState()
    val expenses by expenseViewModel.expenses.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("آمار و گزارش‌ها", style = MaterialTheme.typography.titleLarge)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = period == AnalyticsPeriod.TODAY, onClick = { analyticsViewModel.setPeriod(AnalyticsPeriod.TODAY) }, label = { Text("امروز") })
            FilterChip(selected = period == AnalyticsPeriod.WEEK, onClick = { analyticsViewModel.setPeriod(AnalyticsPeriod.WEEK) }, label = { Text("۷ روز اخیر") })
            FilterChip(selected = period == AnalyticsPeriod.MONTH, onClick = { analyticsViewModel.setPeriod(AnalyticsPeriod.MONTH) }, label = { Text("۳۰ روز اخیر") })
        }

        report?.let { r ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatLine("فروش کل (درآمد)", r.revenue)
                    StatLine("بهای تمام‌شده فروخته‌شده (COGS)", r.costOfGoodsSold)
                    StatLine("هزینه‌ها", r.expenses)
                    StatLine("سود خالص (حسابداری)", r.netProfit, emphasize = true)
                    // Deliberately shown as a *separate* figure from net profit, per spec:
                    // "مانده نقدی را با سود حسابداری اشتباه نگیر"
                    StatLine("بدهی ما به فروشندگان (نسیه)", r.cashOwedToSuppliers)
                    StatLine("بدهی مشتریان به ما (نسیه)", r.cashOwedByCustomers)
                }
            }
        }

        Text("هزینه‌های ثبت‌شده", style = MaterialTheme.typography.titleLarge)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(expenses) { expense ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(expense.description, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "${"%,.0f".format(expense.amount)} تومان  •  ${expense.category}  •  ${JalaliDate.format(expense.date)}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatLine(label: String, value: Double, emphasize: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = if (emphasize) MaterialTheme.typography.titleLarge else MaterialTheme.typography.bodyLarge)
        Text(
            "${"%,.0f".format(value)} تومان",
            style = if (emphasize) MaterialTheme.typography.titleLarge else MaterialTheme.typography.bodyLarge
        )
    }
}
