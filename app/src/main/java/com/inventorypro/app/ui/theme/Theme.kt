package com.inventorypro.app.ui.theme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
private val Light=lightColorScheme(primary=Color(0xFF6C3CE9),secondary=Color(0xFF00BFA6),tertiary=Color(0xFFFF8A00))
private val Dark=darkColorScheme(primary=Color(0xFFB39DDB),secondary=Color(0xFF64FFDA),tertiary=Color(0xFFFFCC80))
@Composable fun InventoryProTheme(dark:Boolean=isSystemInDarkTheme(),content: @Composable () -> Unit){
 MaterialTheme(colorScheme=if(dark)Dark else Light,typography=Typography(),content=content)
}
