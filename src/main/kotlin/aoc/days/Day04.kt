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
            if (isCorrectInstructionNumber(num, rightTrimmed)) {
                return num
            }
        }
        return max
    }

    private fun isCorrectInstructionNumber(numInstructions: Long, barCode: CharArray): Boolean {
        for (mod in 0 until numInstructions) {
            val distinctCharCount = barCode
                .filterIndexed { index, _ -> index % numInstructions == mod }
                .filter { it != '?' }
                .distinct()
                .count()
            if (distinctCharCount > 1) return false
        }
        return true
    }
}
