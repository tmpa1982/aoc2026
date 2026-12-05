package aoc.days

import aoc.Day

object Day04 : Day {
    override fun part1(input: String) = solvePart1(input)

    override fun part2(input: String) = solvePart2(input)

    fun solvePart1(input: String): Long {
        val x = input
            .lines()
            .dropLastWhile { it.isEmpty() }
            .map { minimumInstructions(it) }

        return x.sum()
    }

    fun solvePart2(input: String): Long {
        val oneLine = input.lines().joinToString("")
        return minimumInstructions(oneLine)
    }

    fun minimumInstructions(barCode: String): Long {
        val rightTrimmed = barCode.trimEnd { it == '?' }.toCharArray()
        val chars = rightTrimmed
            .distinct()
            .filter { it != '?' }
        if (chars.size < 2) return 1L
        val min = chars.size
        val max = rightTrimmed.size.toLong()
        for (num in min until max) {
            if (fits(num, rightTrimmed)) {
                return num
            }
        }
        return max
    }

    private fun fits(period: Long, barCode: CharArray): Boolean {
        // slots[s] is the color already seen at the positions that are s mod period, '?' if none yet.
        val slots = CharArray(period.toInt()) { '?' }
        for ((index, c) in barCode.withIndex()) {
            if (c == '?') continue
            val slot = (index % period).toInt()
            if (slots[slot] == '?') {
                slots[slot] = c
            } else if (slots[slot] != c) {
                return false
            }
        }
        return true
    }
}
