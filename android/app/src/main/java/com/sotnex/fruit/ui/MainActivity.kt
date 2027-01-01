package com.sotnex.fruit.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sotnex.fruit.SotnexApplication
import com.sotnex.fruit.ui.theme.SotnexFruitTheme
import com.sotnex.fruit.viewmodel.ViewModelFactory

private sealed class Tab(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Tab("home", "خانه", Icons.Default.Home)
    object Purchase : Tab("purchase", "خرید", Icons.Default.ShoppingCart)
    object Sale : Tab("sale", "فروش", Icons.Default.Sell)
    object Inventory : Tab("inventory", "موجودی", Icons.Default.Inventory)
    object Analytics : Tab("analytics", "آمار", Icons.Default.BarChart)
    object Profile : Tab("profile", "پروفایل", Icons.Default.AccountCircle)
}

private val tabs = listOf(Tab.Home, Tab.Purchase, Tab.Sale, Tab.Inventory, Tab.Analytics, Tab.Profile)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as SotnexApplication
        val factory = ViewModelFactory(app.repository)

        setContent {
            SotnexFruitTheme {
                // Spec: "زبان فارسی و چیدمان RTL"
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Surface(modifier = Modifier.fillMaxSize()) {
                        SotnexFruitApp(factory)
                    }
                }
            }
        }
    }
}

@Composable
private fun SotnexFruitApp(factory: ViewModelFactory) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = backStackEntry?.destination
                tabs.forEach { tab ->
                    NavigationBarItem(
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Tab.Home.route,
            modifier = Modifier,
        ) {
            composable(Tab.Home.route) { HomeScreen(innerPadding) }
            composable(Tab.Purchase.route) {
                PurchaseScreen(innerPadding, viewModel(factory = factory))
            }
            composable(Tab.Sale.route) {
                SaleScreen(innerPadding, viewModel(factory = factory))
            }
            composable(Tab.Inventory.route) {
                InventoryScreen(innerPadding, viewModel(factory = factory))
            }
            composable(Tab.Analytics.route) {
                AnalyticsScreen(innerPadding, viewModel(factory = factory), viewModel(factory = factory))
            }
            composable(Tab.Profile.route) { ProfileScreen(innerPadding) }
        }
    }
}
