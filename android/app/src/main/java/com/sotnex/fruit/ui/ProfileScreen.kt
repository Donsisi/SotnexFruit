package com.sotnex.fruit.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sotnex.fruit.BuildConfig

@Composable
fun ProfileScreen(padding: PaddingValues) {
    Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("پروفایل و تنظیمات", style = MaterialTheme.typography.titleLarge)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("میوه‌یار", style = MaterialTheme.typography.titleLarge)
                Text("مدیریت خرید و فروش")
                Text("نسخه ${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.bodyMedium)
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("ذخیره‌سازی: کاملاً آفلاین (Room / SQLite) — بدون نیاز به اینترنت")
            }
        }

        Text(
            "سازنده برنامه : سیاوش ستوده نیا",
            style = MaterialTheme.typography.labelSmall
        )
    }
}
