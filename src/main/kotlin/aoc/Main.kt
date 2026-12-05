package aoc

import java.io.File
import kotlin.system.exitProcess
import kotlin.time.measureTimedValue

private const val LAST_DAY = 12

fun main(args: Array<String>) {
    val requested = args.map { it.toIntOrNull() ?: usage("not a day number: $it") }
    val days = if (requested.isEmpty()) {
        (1..LAST_DAY).associateWith(::findDay).filterValues { it != null }
    } else {
        requested.associateWith(::findDay)
    }
    if (days.isEmpty()) usage("no days implemented yet")
    var failed = false
    for ([number, day] in days) {
        if (!runDay(number, day)) failed = true
    }
    if (failed) exitProcess(1)
}

private fun findDay(number: Int): Day? {
    val name = "Day%02d".format(number)
    val cls = try {
        Class.forName("aoc.days.$name")
    } catch (_: ClassNotFoundException) {
        return null
    }
    val instance = try {
        cls.getField("INSTANCE").get(null)
    } catch (_: NoSuchFieldException) {
        null
    }
    return instance as? Day ?: fail("aoc.days.$name must be declared as `object $name : Day`")
}

private fun runDay(number: Int, day: Day?): Boolean {
    if (day == null) {
        System.err.println("Day $number: not implemented (expected object aoc.days.Day%02d)".format(number))
        return false
    }
    val file = File("inputs/day%02d.txt".format(number))
    if (!file.exists()) {
        System.err.println("Day $number: no input, save it to ${file.path} (https://adventofcode.com/2026/day/$number/input)")
        return false
    }
    val input = file.readText().trimEnd('\r', '\n')

    println("Day $number")
    var succeeded = true
    for ([part, solve] in listOf(1 to day::part1, 2 to day::part2)) {
        try {
            val [answer, time] = measureTimedValue { solve(input) }
            println("  Part $part: ${answer ?: "-"}  ($time)")
        } catch (e: IllegalArgumentException) {
            System.err.println("  Part $part: error: ${e.message}")
            succeeded = false
        }
    }
    return succeeded
}

private fun usage(message: String): Nothing {
    System.err.println("error: $message")
    System.err.println("usage: ./gradlew run [--args=\"<day> [<day> ...]\"]")
    exitProcess(1)
}

private fun fail(message: String): Nothing {
    System.err.println("error: $message")
    exitProcess(1)
}
