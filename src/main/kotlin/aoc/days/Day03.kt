package aoc.days

import aoc.Day
import kotlin.math.min

object Day03 : Day {
    override fun part1(input: String) = countSquares(input, withRotation = false)

    override fun part2(input: String) = countSquares(input, withRotation = true)

    private fun countSquares(input: String, withRotation: Boolean): Long {
        val lines = input.lines().dropLastWhile { it.isEmpty() }
        val width = lines.firstOrNull()?.length ?: 0
        for ([index, line] in lines.withIndex()) {
            require(line.length == width) { "row ${index + 1} is ${line.length} wide, not $width" }
            val unknown = line.firstOrNull { it != '#' && it != '.' }
            require(unknown == null) { "not '#' or '.': '$unknown' in row ${index + 1}" }
        }
        val height = lines.size
        var result = 0L
        for (row in 0 until height - 1) {
            for (col in 0 until width - 1) {
                val c = lines[row][col]
                if (c == '#') {
                    result += countSquaresFrom(row, col, lines, width, height, withRotation)
                }
            }
        }
        return result
    }

    private fun countSquaresFrom(
        row: Int,
        col: Int,
        lines: List<String>,
        width: Int,
        height: Int,
        withRotation: Boolean,
    ): Long {
        var result = 0L
        // From the top corner, the right one is dx columns over and tilt rows down, and the left
        // one dx rows down and tilt columns left; the bottom one takes both steps.
        for (dx in 1 until min(width - col, height - row)) {
            val maxTilt = if (withRotation) min(col, height - 1 - row - dx) else 0
            for (tilt in 0 .. maxTilt) {
                if (lines[row + dx][col - tilt] != '#') continue
                if (lines[row + tilt][col + dx] != '#') continue
                if (lines[row + dx + tilt][col + dx - tilt] != '#') continue
                ++result
            }
        }
        return result
    }
}
