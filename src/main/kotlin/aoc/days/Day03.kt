package aoc.days

import aoc.Day
import kotlin.math.min

object Day03 : Day {
    override fun part1(input: String) = countSquares(input, withRotation = false)

    override fun part2(input: String) = countSquares(input, withRotation = true)

    private fun countSquares(input: String, withRotation: Boolean): Long {
        val lines = input.lines().dropLastWhile { it.isEmpty() }
        val width = lines.firstOrNull()?.length ?: 0
        for ((index, line) in lines.withIndex()) {
            require(line.length == width) { "row ${index + 1} is ${line.length} wide, not $width" }
            val unknown = line.firstOrNull { it != '#' && it != '.' }
            require(unknown == null) { "not '#' or '.': '$unknown' in row ${index + 1}" }
        }
        var result = 0L
        for (row in 0 until lines.size - 1) {
            for (col in 0 until width - 1) {
                val c = lines[row][col]
                if (c == '#') {
                    result += countSquares(row, col, lines, withRotation)
                }
            }
        }
        return result
    }

    private fun countSquares(row: Int, col: Int, lines: List<String>, withRotation: Boolean): Long {
        val rotation = calculateRotation(row, col, lines)
        var result = 0L
        for (width in 1 until rotation.maxWidth) {
            val maxTilt = if (withRotation) rotation.maxTilt(width) else 0
            for (tilt in 0 .. maxTilt) {
                if (lines[row + width][col - tilt] != '#') continue
                if (lines[row + tilt][col + width] != '#') continue
                if (lines[row + width + tilt][col + width - tilt] != '#') continue
                ++result
            }
        }
        return result
    }

    private fun calculateRotation(row: Int, col: Int, lines: List<String>): Rotation {
        val width = lines[0].length
        val height = lines.size
        val maxWidth = width - col
        val maxHeight = height - row
        val maxLength = min(maxWidth, maxHeight)
        val result = Rotation(maxLength, col, maxHeight)
        return result
    }
}

private class Rotation(val maxWidth: Int, private val col: Int, private val maxHeight: Int) {
    fun maxTilt(length: Int): Int {
        return min(col, maxHeight - 1 - length)
    }
}
