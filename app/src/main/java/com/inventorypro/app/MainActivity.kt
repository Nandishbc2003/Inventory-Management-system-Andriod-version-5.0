package com.inventorypro.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.inventorypro.app.ui.screens.*
import com.inventorypro.app.ui.theme.InventoryProTheme
import com.inventorypro.app.viewmodel.InventoryViewModel

class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  setContent{InventoryProTheme{AppRoot()}}
 }
}
@Composable fun AppRoot(vm:InventoryViewModel=viewModel()){
 val nav=rememberNavController(); val back by nav.currentBackStackEntryAsState(); val route=back?.destination?.route?:"dashboard"
 val tabs=listOf(Triple("dashboard","Dashboard",Icons.Default.Dashboard),Triple("products","Products",Icons.Default.Inventory),Triple("stock","Stock",Icons.Default.SwapVert),Triple("orders","Orders",Icons.Default.Receipt),Triple("more","50 Features",Icons.Default.Apps))
 Scaffold(bottomBar={
  NavigationBar{tabs.forEach{(r,label,icon)->NavigationBarItem(selected=route==r,onClick={nav.navigate(r){launchSingleTop=true}},icon={Icon(icon,null)},label={Text(label)})}}
 }){pad->
  NavHost(nav,startDestination="dashboard",modifier=Modifier.padding(pad)){
   composable("dashboard"){DashboardScreen(vm)}
   composable("products"){ProductsScreen(vm)}
   composable("stock"){StockScreen(vm)}
   composable("orders"){OrdersScreen(vm)}
   composable("parties"){PartiesScreen(vm)}
   composable("reports"){ReportsScreen(vm)}
   composable("scanner"){ScannerScreen()}
   composable("more"){MoreScreen(vm){nav.navigate("scanner")}}
  }
 }
 // Quick access note: Parties & Reports are reachable by adding buttons / navigating to "parties" & "reports" routes.
}
