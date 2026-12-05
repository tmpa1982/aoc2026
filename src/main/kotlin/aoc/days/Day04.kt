package aoc.days

import aoc.Day

object Day04 : Day {
    override fun part1(input: String) = barCodes(input).sumOf(::minimumInstructions)

    override fun part2(input: String) = minimumInstructions(barCodes(input).joinToString(""))

    private fun barCodes(input: String): List<String> {
        val lines = input.lines().dropLastWhile { it.isEmpty() }
        for ([index, line] in lines.withIndex()) {
            val unknown = line.firstOrNull { it != '?' && it !in 'a'..'z' }
            require(unknown == null) { "not a color or '?': '$unknown' in line ${index + 1}" }
        }
        return lines
    }

    fun minimumInstructions(barCode: String): Int {
        val colors = barCode.toSet() - '?'
        if (colors.size < 2) return 1
        // A period as long as the bar code gives every position its own slot, so one always fits.
        return (colors.size..barCode.length).first { fits(it, barCode) }
    }

    private fun fits(period: Int, barCode: String): Boolean {
        // slots[s] is the color already seen at the positions that are s mod period, '?' if none yet.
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
