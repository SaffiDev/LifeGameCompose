package core

import java.io.File
import kotlin.random.Random

class LifeGrid {

    companion object {
        const val ROWS = 90
        const val COLS = 120
        const val CELL_SIZE = 8
    }

    private val cells = Array(ROWS) { BooleanArray(COLS) }

    operator fun get(r: Int, c: Int): Boolean =
        cells[r.mod(ROWS)][c.mod(COLS)]

    operator fun set(r: Int, c: Int, value: Boolean) {
        cells[r.mod(ROWS)][c.mod(COLS)] = value
    }

    fun toggle(x: Int, y: Int) {
        val r = y / CELL_SIZE
        val c = x / CELL_SIZE
        if (r in 0 until ROWS && c in 0 until COLS) {
            this[r, c] = !this[r, c]
        }
    }

    fun update() {
        val next = Array(ROWS) { BooleanArray(COLS) }
        for (r in 0 until ROWS) {
            for (c in 0 until COLS) {
                val neighbors = countNeighbors(r, c)
                next[r][c] = if (cells[r][c]) neighbors in 2..3 else neighbors == 3
            }
        }
        next.forEachIndexed { r, row -> row.copyInto(cells[r]) }
    }

    private fun countNeighbors(r: Int, c: Int): Int {
        var count = 0
        for (dr in -1..1) for (dc in -1..1) if (dr != 0 || dc != 0) {
            if (cells[(r + dr).mod(ROWS)][(c + dc).mod(COLS)]) count++
        }
        return count
    }

    fun clear() = cells.forEach { it.fill(false) }

    fun addRandomPattern() {
        val patterns = listOf(
            listOf(0 to 0, 1 to 1, 2 to 0, 2 to 1, 1 to 2), // Планер
            listOf(1 to 0, 1 to 1, 1 to 2),                 // Блинкер
            listOf(1 to 1, 1 to 2, 1 to 3, 2 to 1, 2 to 2, 2 to 3) // Жаба
        )
        val pattern = patterns.random()
        val ox = Random.nextInt(10, COLS - 20)
        val oy = Random.nextInt(10, ROWS - 20)
        pattern.forEach { (dr, dc) -> this[oy + dr, ox + dc] = true }
    }

    // Сохранение/загрузка
    private val file = File("life_save.txt")

    fun save() {
        val sb = StringBuilder()
        for (r in 0 until ROWS) {
            for (c in 0 until COLS) {
                sb.append(if (this[r, c]) '1' else '0')
            }
            sb.append('\n')
        }
        file.writeText(sb.toString())
    }

    fun load() {
        if (file.exists()) {
            val lines = file.readLines()
            clear()
            lines.forEachIndexed { r, line ->
                if (r < ROWS) {
                    line.forEachIndexed { c, ch ->
                        if (c < COLS && ch == '1') this[r, c] = true
                    }
                }
            }
        }
    }
}

private fun Int.mod(n: Int): Int = (this % n + n) % n