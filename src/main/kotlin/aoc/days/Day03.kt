package aoc.days

import aoc.Day
import kotlin.math.min

object Day03 : Day {
    override fun part1(input: String) = countSquares(input)

    override fun part2(input: String) = countSquaresRotated(input)

    private fun countSquares(input: String): Int {
        val lines = input.lines()
        val width = lines[0].length
        var result = 0
        for (row in 0 until lines.size - 1) {
            for (col in 0 until width - 1) {
                val c = lines[row][col]
                if (c == '#') {
                    result += countSquares(row, col, lines)
                }
            }
        }
        return result
    }

    private fun countSquares(row: Int, col: Int, lines: List<String>): Int {
        val maxSquareSize = calculateMaxSize(row, col, lines)
        var result = 0
        for (i in 1 until maxSquareSize) {
            if (lines[row + i][col] != '#') continue
            if (lines[row][col + i] != '#') continue
            if (lines[row + i][col + i] != '#') continue
            ++result
        }
        return result
    }

    private fun calculateMaxSize(row: Int, col: Int, lines: List<String>): Int {
        val width = lines[0].length
        val height = lines.size
        val maxWidth = width - col
        val maxHeight = height - row
        return min(maxWidth, maxHeight)
    }

    private fun countSquaresRotated(input: String): Int {
        val lines = input.lines()
        val width = lines[0].length
        var result = 0
        for (row in 0 until lines.size - 1) {
            for (col in 0 until width - 1) {
                val c = lines[row][col]
                if (c == '#') {
                    result += countSquaresRotated(row, col, lines)
                }
            }
        }
        return result
    }

    private fun countSquaresRotated(row: Int, col: Int, lines: List<String>): Int {
        val rotation = calculateRotation(row, col, lines)
        var result = 0
        for (width in 1 until rotation.maxWidth) {
            for (tilt in 0 .. rotation.maxTilt(width)) {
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

class Rotation(val maxWidth: Int, private val col: Int, private val maxHeight: Int) {
    fun maxTilt(length: Int): Int {
        return min(col, maxHeight - 1 - length)
    }

    override fun toString(): String {
        return "Width: $maxWidth, Max Height: $maxHeight, Col: $col"
    }
}