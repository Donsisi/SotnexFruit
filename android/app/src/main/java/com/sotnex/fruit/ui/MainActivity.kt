package com.sotnex.fruit.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.topBar
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sotnex.fruit.R

@Composable
fun MainActivity(
    savedInstanceState: Bundle? = null
) {
    setContent {
        Scaffold(
            bottomBar = {
                BottomNavigation(modifier = Modifier.fillMaxWidth()) {
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        label = { Text("خانه") },
                        selected = true,
                        onClick = {}
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                        label = { Text("خرید") },
                        selected = true,
                        onClick = {}
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.Food, contentDescription = null) },
                        label = { Text("فروش") },
                        selected = true,
                        onClick = {}
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.BarChart, contentDescription = null) },
                        label = { Text("آمار") },
                        selected = true,
                        onClick = {}
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = null) },
                        label = { Text(" Profil") },
                        selected = true,
                        onClick = {}
                    )
                }
            }
        ) {
            HomeScreen()
        }
    }
}