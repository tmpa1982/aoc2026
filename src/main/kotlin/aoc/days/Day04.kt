package aoc.days

import aoc.Day
import aoc.linesOf

object Day04 : Day {
    override fun part1(input: String) = barCodes(input).sumOf(::minimumInstructions)

    override fun part2(input: String) = minimumInstructions(barCodes(input).joinToString(""))

    private fun barCodes(input: String) = input.linesOf(('a'..'z').joinToString("") + '?')

    internal fun minimumInstructions(barCode: String): Int {
        val colors = barCode.toSet() - '?'
        if (colors.size < 2) return 1
        return (colors.size..barCode.length).first { fits(it, barCode) }
    }

    private fun fits(period: Int, barCode: String): Boolean {
        val slots = CharArray(period) { '?' }
        for ([index, c] in barCode.withIndex()) {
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
