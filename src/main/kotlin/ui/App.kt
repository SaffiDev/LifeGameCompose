package ui

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import core.LifeGrid
import ui.components.ControlPanel
import ui.components.GameCanvas
import ui.theme.AppTheme

@Composable
@Preview
fun App() {
    // === СОСТОЯНИЯ ===
    val grid = remember { LifeGrid() }
    var running by remember { mutableStateOf(false) }
    var speed by remember { mutableStateOf(100) }
    var darkMode by remember { mutableStateOf(true) }
    var showGrid by remember { mutableStateOf(true) }
    var scale by remember { mutableStateOf(1f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }
    var showHelp by remember { mutableStateOf(false) }  // ← ПОМОЩЬ

    AppTheme(darkMode) {
        Window(
            onCloseRequest = { System.exit(0) },
            title = "Игра «Жизнь»",
            state = rememberWindowState(width = 1200.dp, height = 800.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // === ПАНЕЛЬ УПРАВЛЕНИЯ ===
                ControlPanel(
                    running = running,
                    onToggleRunning = { running = !running },
                    speed = speed,
                    onSpeedChange = { speed = it },
                    darkMode = darkMode,
                    onToggleTheme = { darkMode = !darkMode },
                    showGrid = showGrid,
                    onToggleGrid = { showGrid = !showGrid },
                    onAddPattern = { grid.addRandomPattern() },
                    onClear = { grid.clear() },
                    onSave = { grid.save() },
                    onLoad = { grid.load() },
                    onResetView = {
                        scale = 1f
                        offsetX = 0f
                        offsetY = 0f
                    },
                    showHelp = showHelp,
                    onToggleHelp = { showHelp = !showHelp }
                )

                // === ИГРОВОЕ ПОЛЕ ===
                GameCanvas(
                    grid = grid,
                    running = running,
                    speed = speed,
                    showGrid = showGrid,
                    scale = scale,
                    offsetX = offsetX,
                    offsetY = offsetY,
                    onScaleChange = { scale = it },
                    onOffsetChange = { dx, dy -> offsetX += dx; offsetY += dy },
                    onCellToggle = { x, y -> grid.toggle(x, y) }
                )
            }

            // === МОДАЛЬНОЕ ОКНО ПОМОЩИ ===
            if (showHelp) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.8f))
                        .clickable { showHelp = false }
                ) {
                    Card(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .width(520.dp)
                            .padding(16.dp),
                        backgroundColor = Color(30, 30, 30),
                        elevation = 12.dp
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "УПРАВЛЕНИЕ — ИГРА «ЖИЗНЬ»",
                                style = MaterialTheme.typography.h5,
                                color = Color(0xFF00C853),
                                modifier = Modifier.padding(bottom = 20.dp)
                            )

                            val helpTextStyle = MaterialTheme.typography.body1.copy(color = Color.White)
                            Text("ЛКМ — поставить/убрать клетку", style = helpTextStyle)
                            Text("Запуск / Пауза — начать/остановить", style = helpTextStyle)
                            Text("R — добавить случайную фигуру", style = helpTextStyle)
                            Text("C — очистить поле", style = helpTextStyle)
                            Text("S — сохранить поле", style = helpTextStyle)
                            Text("L — загрузить поле", style = helpTextStyle)
                            Text("T — переключить тему", style = helpTextStyle)
                            Text("G — показать/скрыть сетку", style = helpTextStyle)
                            Text("Z — сбросить масштаб и позицию", style = helpTextStyle)
                            Text("Колесо мыши — масштаб", style = helpTextStyle)
                            Text("ЛКМ + тянуть — панорамирование", style = helpTextStyle)
                            Text("Быстрее / Медленнее — скорость", style = helpTextStyle)

                            Spacer(modifier = Modifier.height(28.dp))

                            Button(
                                onClick = { showHelp = false },
                                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF00C853))
                            ) {
                                Text("ЗАКРЫТЬ", color = Color.Black)
                            }
                        }
                    }
                }
            }
        }
    }
}