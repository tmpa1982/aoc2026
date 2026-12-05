package aoc.days

import aoc.Day

object Day04 : Day {
    override fun part1(input: String) = input
        .lines()
        .dropLastWhile { it.isEmpty() }
        .sumOf(::minimumInstructions)

    override fun part2(input: String) = minimumInstructions(input.lines().joinToString(""))

    fun minimumInstructions(barCode: String): Int {
        val colors = barCode.toSet() - '?'
        if (colors.size < 2) return 1
        // A period as long as the bar code gives every position its own slot, so one always fits.
        return (colors.size..barCode.length).first { fits(it, barCode) }
    }

    private fun fits(period: Int, barCode: String): Boolean {
        // slots[s] is the color already seen at the positions that are s mod period, '?' if none yet.
        val slots = CharArray(period) { '?' }
        for ((index, c) in barCode.withIndex()) {
            if (c == '?') continue
            val slot = index % period
            if (slots[slot] == '?') {
                slots[slot] = c
            } else if (slots[slot] != c) {
                return false
            }
        }
        return true
    }
}
