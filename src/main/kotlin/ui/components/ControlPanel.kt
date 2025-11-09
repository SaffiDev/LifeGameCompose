package ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ControlPanel(
    running: Boolean,
    onToggleRunning: () -> Unit,
    speed: Int,
    onSpeedChange: (Int) -> Unit,
    darkMode: Boolean,
    onToggleTheme: () -> Unit,
    showGrid: Boolean,
    onToggleGrid: () -> Unit,
    onAddPattern: () -> Unit,
    onClear: () -> Unit,
    onSave: () -> Unit,
    onLoad: () -> Unit,
    onResetView: () -> Unit,
    showHelp: Boolean,
    onToggleHelp: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Button(onClick = onToggleRunning) {
                Text(if (running) "Пауза" else "Запуск")
            }
            Spacer(Modifier.width(8.dp))

            // КНОПКА ПОМОЩИ
            Button(onClick = onToggleHelp) {
                Text(if (showHelp) "×" else "?", color = Color.White)
            }
            Spacer(Modifier.width(8.dp))

            Button(onClick = onAddPattern) { Text("R") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onClear) { Text("C") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onSave) { Text("S") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onLoad) { Text("L") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onToggleTheme) { Text("T") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onToggleGrid) { Text("G") }
            Spacer(Modifier.width(8.dp))
            Button(onClick = onResetView) { Text("Z") }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Скорость: ${1000/speed} пок/с", color = Color.LightGray)
            Spacer(Modifier.width(8.dp))
            Button(onClick = { onSpeedChange((speed - 20).coerceAtLeast(20)) }) {
                Text("Быстрее")
            }
            Spacer(Modifier.width(4.dp))
            Button(onClick = { onSpeedChange((speed + 20).coerceAtMost(500)) }) {
                Text("Медленнее")
            }
        }
    }
}