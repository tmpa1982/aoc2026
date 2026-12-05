package aoc.days

import aoc.Day

object Day05 : Day {
    override fun part1(input: String): Int {
        val buttons = input
            .split(' ')
            .map { it.trimStart('[') }
            .map { it.trimEnd(']') }
            .map { createButton(it) }
        return solve(buttons, 0, 1).sum()
    }

    private fun createButton(input: String): Button {
        val number = input.toIntOrNull()
        if (number != null) {
            return NumberButton(number)
        }

        if (input.startsWith('*')) {
            val number = input.substring(1).toInt()
            return MultiplicationButton(number)
        }

        if (input.startsWith('/')) {
            val number = input.substring(1).toInt()
            return DivisionButton(number)
        }

        val parts = input.split("->")
        if (parts.size == 2) {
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
