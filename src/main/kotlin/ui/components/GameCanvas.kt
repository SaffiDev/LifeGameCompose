package ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import core.LifeGrid
import kotlinx.coroutines.delay

@Composable
fun GameCanvas(
    grid: LifeGrid,
    running: Boolean,
    speed: Int,
    showGrid: Boolean,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    onScaleChange: (Float) -> Unit,
    onOffsetChange: (Float, Float) -> Unit,
    onCellToggle: (Int, Int) -> Unit
) {
    // === ОБНОВЛЕНИЕ ГРИДА ===
    LaunchedEffect(running, speed) {
        while (running) {
            grid.update()
            delay(speed.toLong())
        }
    }

    // === СТАРТОВЫЕ ФИГУРЫ ===
    LaunchedEffect(Unit) {
        repeat(3) { grid.addRandomPattern() }
    }

    // === КАНВАС С ПОДДЕРЖКОЙ ВВОДА ===
    Canvas(
        modifier = Modifier
            .size((LifeGrid.COLS * LifeGrid.CELL_SIZE).dp, (LifeGrid.ROWS * LifeGrid.CELL_SIZE).dp)
            .background(Color(25, 25, 25))
            // КЛИК ПО КЛЕТКЕ
            .pointerInput(Unit) {
                if (!running) {
                    detectTapGestures { offset ->
                        val cellX = ((offset.x - offsetX) / scale).toInt() / LifeGrid.CELL_SIZE
                        val cellY = ((offset.y - offsetY) / scale).toInt() / LifeGrid.CELL_SIZE
                        onCellToggle(cellX, cellY)
                    }
                }
            }
            // ПЕРЕТАСКИВАНИЕ
            .pointerInput(Unit) {
                detectDragGestures { _, drag ->
                    onOffsetChange(drag.x, drag.y)
                }
            }
            // КОЛЕСО МЫШИ (масштаб)
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        event.changes.forEach { change ->
                            if (change.scrollDelta.y != 0f) {
                                val newScale = (scale * if (change.scrollDelta.y > 0) 1.1f else 0.9f).coerceIn(0.5f, 5f)
                                onScaleChange(newScale)
                            }
                        }
                    }
                }
            }
    ) {
        // === РАЗМЕР КАНВАСА ===
        val canvasWidth = drawContext.size.width
        val canvasHeight = drawContext.size.height

        // === СЕТКА ===
        if (showGrid) {
            for (x in 0..canvasWidth.toInt() step LifeGrid.CELL_SIZE) {
                drawLine(
                    Color(40, 40, 40),
                    Offset(x * scale + offsetX, offsetY),
                    Offset(x * scale + offsetX, canvasHeight * scale + offsetY)
                )
            }
            for (y in 0..canvasHeight.toInt() step LifeGrid.CELL_SIZE) {
                drawLine(
                    Color(40, 40, 40),
                    Offset(offsetX, y * scale + offsetY),
                    Offset(canvasWidth * scale + offsetX, y * scale + offsetY)
                )
            }
        }

        // === КЛЕТКИ ===
        for (r in 0 until LifeGrid.ROWS) {
            for (c in 0 until LifeGrid.COLS) {
                if (grid[r, c]) {
                    val x = c * LifeGrid.CELL_SIZE * scale + offsetX
                    val y = r * LifeGrid.CELL_SIZE * scale + offsetY
                    drawRect(
                        color = Color(0, 255, 0),
                        topLeft = Offset(x, y),
                        size = Size(LifeGrid.CELL_SIZE * scale - 1, LifeGrid.CELL_SIZE * scale - 1)
                    )
                }
            }
        }
    }
}