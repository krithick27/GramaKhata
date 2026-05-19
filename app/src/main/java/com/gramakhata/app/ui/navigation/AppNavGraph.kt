package com.gramakhata.app.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gramakhata.app.domain.model.TransactionType
import com.gramakhata.app.ui.screens.customers.AddEditCustomerScreen
import com.gramakhata.app.ui.screens.customers.CustomerDetailScreen
import com.gramakhata.app.ui.screens.customers.CustomerListScreen
import com.gramakhata.app.ui.screens.dashboard.DashboardScreen
import com.gramakhata.app.ui.screens.reports.ReportsScreen
import com.gramakhata.app.ui.screens.settings.SettingsScreen
import com.gramakhata.app.ui.screens.transactions.AddTransactionScreen
import com.gramakhata.app.viewmodel.SettingsViewModel

private val bottomDestinations = listOf(
    Routes.DASHBOARD to "Home",
    Routes.CUSTOMERS to "Customers",
    Routes.REPORTS to "Reports",
    Routes.SETTINGS to "Settings"
)

@Composable
fun GramaKhataAppRoot(settingsViewModel: SettingsViewModel = hiltViewModel()) {
    val settings by settingsViewModel.settings.collectAsStateWithLifecycle()
    com.gramakhata.app.ui.theme.GramaKhataTheme(themeMode = settings.themeMode) {
        val navController = rememberNavController()
        val backStack by navController.currentBackStackEntryAsState()
        val currentRoute = backStack?.destination?.route
        val showBottomBar = currentRoute in bottomDestinations.map { it.first }

        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        bottomDestinations.forEach { (route, label) ->
                            NavigationBarItem(
                                selected = currentRoute == route,
                                onClick = {
                                    navController.navigate(route) {
                                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        when (route) {
                                            Routes.DASHBOARD -> Icons.Default.Home
                                            Routes.CUSTOMERS -> Icons.Default.People
                                            Routes.REPORTS -> Icons.Default.Receipt
                                            else -> Icons.Default.Settings
                                        },
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = Routes.DASHBOARD,
                modifier = Modifier.padding(padding)
            ) {
                composable(Routes.DASHBOARD) {
                    DashboardScreen(
                        onAddCustomer = { navController.navigate(Routes.ADD_CUSTOMER) },
                        onAddCredit = {
                            navController.navigate("${Routes.ADD_TRANSACTION}?type=CREDIT")
                        },
                        onPaymentReceived = {
                            navController.navigate("${Routes.ADD_TRANSACTION}?type=DEBIT")
                        },
                        onCustomerClick = { navController.navigate(Routes.customerDetail(it)) }
                    )
                }
                composable(Routes.CUSTOMERS) {
                    CustomerListScreen(
                        onAddCustomer = { navController.navigate(Routes.ADD_CUSTOMER) },
                        onCustomerClick = { navController.navigate(Routes.customerDetail(it)) }
                    )
                }
                composable(Routes.ADD_CUSTOMER) {
                    AddEditCustomerScreen(
                        onBack = { navController.popBackStack() },
                        onSaved = { navController.popBackStack() }
                    )
                }
                composable(
                    Routes.EDIT_CUSTOMER,
                    arguments = listOf(navArgument("customerId") { type = NavType.StringType })
                ) {
                    AddEditCustomerScreen(
                        onBack = { navController.popBackStack() },
                        onSaved = { navController.popBackStack() }
                    )
                }
                composable(
                    Routes.CUSTOMER_DETAIL,
                    arguments = listOf(navArgument("customerId") { type = NavType.StringType })
                ) {
                    CustomerDetailScreen(
                        onBack = { navController.popBackStack() },
                        onEdit = { navController.navigate(Routes.editCustomer(it)) },
                        onAddTransaction = { customerId, type ->
                            navController.navigate("${Routes.addTransactionForCustomer(customerId)}?type=${type.name}")
                        }
                    )
                }
                composable(
                    route = "${Routes.ADD_TRANSACTION}?type={type}",
                    arguments = listOf(
                        navArgument("type") { type = NavType.StringType; defaultValue = "CREDIT" }
                    )
                ) { entry ->
                    val type = TransactionType.valueOf(entry.arguments?.getString("type") ?: "CREDIT")
                    AddTransactionScreen(
                        initialType = type,
                        onBack = { navController.popBackStack() },
                        onSaved = { navController.popBackStack() }
                    )
                }
                composable(
                    route = "${Routes.ADD_TRANSACTION_FOR_CUSTOMER}?type={type}",
                    arguments = listOf(
                        navArgument("customerId") { type = NavType.StringType },
                        navArgument("type") { type = NavType.StringType; defaultValue = "CREDIT" }
                    )
                ) { entry ->
                    val type = TransactionType.valueOf(entry.arguments?.getString("type") ?: "CREDIT")
                    AddTransactionScreen(
                        initialType = type,
                        onBack = { navController.popBackStack() },
                        onSaved = { navController.popBackStack() }
                    )
                }
                composable(Routes.REPORTS) { ReportsScreen() }
                composable(Routes.SETTINGS) { SettingsScreen() }
            }
        }
    }
}
