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
    var frame by remember { mutableStateOf(0) }

    // автоматическое обновление
    LaunchedEffect(running, speed) {
        while (running) {
            grid.update()
            frame++
            delay(speed.toLong())
        }
    }

    LaunchedEffect(Unit) {
        repeat(3) { grid.addRandomPattern() }
    }

    Canvas(
        modifier = Modifier
            .size(
                (LifeGrid.COLS * LifeGrid.CELL_SIZE).dp,
                (LifeGrid.ROWS * LifeGrid.CELL_SIZE).dp
            )
            .background(Color(25, 25, 25))
            .pointerInput(Unit) {
                if (!running) {
                    detectTapGestures { offset ->
                        val cellX = (offset.x / (LifeGrid.CELL_SIZE * scale)).toInt()
                        val cellY = (offset.y / (LifeGrid.CELL_SIZE * scale)).toInt()
                        onCellToggle(cellX, cellY)
                    }
                }
            }
    ) {
        frame // триггер перерисовки

        val canvasWidth = drawContext.size.width
        val canvasHeight = drawContext.size.height

        if (showGrid) {
            for (x in 0..canvasWidth.toInt() step LifeGrid.CELL_SIZE) {
                drawLine(
                    Color(40, 40, 40),
                    Offset(x.toFloat(), 0f),
                    Offset(x.toFloat(), canvasHeight)
                )
            }
            for (y in 0..canvasHeight.toInt() step LifeGrid.CELL_SIZE) {
                drawLine(
                    Color(40, 40, 40),
                    Offset(0f, y.toFloat()),
                    Offset(canvasWidth, y.toFloat())
                )
            }
        }

        for (r in 0 until LifeGrid.ROWS) {
            for (c in 0 until LifeGrid.COLS) {
                if (grid[r, c]) {
                    drawRect(
                        color = Color(0, 255, 0),
                        topLeft = Offset(
                            c * LifeGrid.CELL_SIZE * scale,
                            r * LifeGrid.CELL_SIZE * scale
                        ),
                        size = Size(
                            LifeGrid.CELL_SIZE * scale - 1,
                            LifeGrid.CELL_SIZE * scale - 1
                        )
                    )
                }
            }
        }
    }
}
