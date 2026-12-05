package aoc.days

import aoc.Day

object Day05 : Day {
    override fun part1(input: String): Int {
        val buttons = parseButtons(input)
        return solve(buttons, 0, 1).sum()
    }

    private fun parseButtons(input: String): List<Button> {
        val tokens = input.split(' ')
        require("" !in tokens) { "expected buttons separated by single spaces" }
        val buttons = tokens
            .map { it.trimStart('[') }
            .map { it.trimEnd(']') }
            .map { createButton(it) }
        return buttons
    }

    override fun part2(input: String): Int {
        val buttons = parseButtons(input)
        var hasNext = false
        val accumulator = mutableSetOf<Int>()
        accumulator.add(0)
        do {
            val newNumbers = solve2(buttons, accumulator)
            accumulator.addAll(newNumbers)
            hasNext = newNumbers.isNotEmpty()
        } while (hasNext)
        return accumulator.sum()
    }

    private fun solve2(buttons: List<Button>, accumulator: Set<Int>): Set<Int> {
        val result = mutableSetOf<Int>()
        for (number in accumulator) {
            for (button in buttons) {
                val newNumber = button.apply(number)
                if (newNumber >= 10000) continue
                if (!accumulator.contains(newNumber)) {
                    result.add(newNumber)
                }
            }
        }
        return result
    }

    private fun createButton(input: String): Button {
        if (input.isNotEmpty() && input.all { it in '0'..'9' }) {
            require(input.length == 1) { "button \"$input\" has more than one digit" }
            return NumberButton(input.toInt())
        }

        if (input.startsWith('*')) {
            val number = operand(input)
            return MultiplicationButton(number)
        }

        if (input.startsWith('/')) {
            val number = operand(input)
            require(number != 0) { "button \"$input\" divides by zero" }
            return DivisionButton(number)
        }

        val parts = input.split("->")
        if (parts.size == 2) {
            require(parts.all { it.length == 1 && it[0] in '0'..'9' }) {
                "button \"$input\" must replace a single digit with a single digit"
            }
            val fromNumber = parts[0].toInt()
            val toNumber = parts[1].toInt()
            return ReplaceDigitButton(fromNumber, toNumber)
        }

        return when (input) {
            "bksp" -> BackspaceButton()
            "oct" -> OctButton()
            else -> throw IllegalArgumentException("unknown button \"$input\"")
        }
    }

    private fun operand(button: String) = requireNotNull(button.substring(1).toIntOrNull()) {
        "button \"$button\" needs a whole number after '${button[0]}'"
    }

    private fun solve(buttons: List<Button>, number: Int, level: Int): Set<Int> {
        val result = mutableSetOf<Int>()
        for (button in buttons) {
            val newNumber = button.apply(number)
            if (newNumber != number && level < 3) {
                result.addAll(solve(buttons, newNumber, level + 1))
            }
            result.add(newNumber)
        }
        return result
    }

    private abstract class Button {
        abstract fun apply(number: Int): Int
    }

    private class BackspaceButton : Button() {
        override fun apply(number: Int) = number / 10
    }

    private class OctButton : Button() {
        override fun apply(number: Int) = number.toString(8).toInt()
    }

    private class NumberButton(val number: Int) : Button() {
        override fun apply(number: Int) = number * 10 + this.number
    }

    private class MultiplicationButton(val number: Int) : Button() {
        override fun apply(number: Int) = number * this.number
    }

    private class DivisionButton(val number: Int) : Button() {
        override fun apply(number: Int) = number / this.number
    }

    private class ReplaceDigitButton(fromNumber: Int, toNumber: Int) : Button() {
        private val fromChar = fromNumber.toString()[0]
        private val toChar = toNumber.toString()[0]

        override fun apply(number: Int) = number
            .toString()
            .replace(fromChar, toChar)
            .toInt()
    }
}
