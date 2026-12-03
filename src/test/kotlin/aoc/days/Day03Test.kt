package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Day03Test {
    @Test
    fun part1_sample1() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
        assertEquals(1L, Day03.part1(input))
    }

    @Test
    fun part1_sample2() {
        val input = """
            .#..#
            .....
            .....
            .#..#
            .....
        """.trimIndent()
        assertEquals(1L, Day03.part1(input))
    }

    @Test
    fun part1_sample3() {
        val input = """
            .....
            .....
            .##..
            .##..
            .....
        """.trimIndent()
        assertEquals(1L, Day03.part1(input))
    }

    @Test
    fun part1_sample4() {
        val input = """
            #..#
            .##.
            .##.
            #..#
        """.trimIndent()
        assertEquals(2L, Day03.part1(input))
    }

    @Test
    fun part1_sample5() {
        val input = """
            #...#
            .....
            ..#.#
            .....
            #.#.#
        """.trimIndent()
        assertEquals(2L, Day03.part1(input))
    }

    @Test
    fun part1_sample6() {
        val input = """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
        """.trimIndent()
        assertEquals(2L, Day03.part1(input))
    }

    @Test
    fun part1_sample7() {
        val input = """
            .##..
            .##.#
            .....
            #.##.
            ..##.
        """.trimIndent()
        assertEquals(2L, Day03.part1(input))
    }

    @Test
    fun part1_sample8() {
        val input = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent()
        assertEquals(5L, Day03.part1(input))
    }

    @Test
    fun part1_sample9() {
        val input = """
            #####
            #####
            #####
            #####
            #####
        """.trimIndent()
        assertEquals(30L, Day03.part1(input))
    }

    // The wide and tall grids below are each other's transpose, with the same squares. Square
    // grids can't tell the grid's width from its height, so these catch the two being mixed up.
    @Test
    fun part1_wide() {
        val input = """
            .#...##
            #.#..##
            .#.....
        """.trimIndent()
        assertEquals(1L, Day03.part1(input))
    }

    @Test
    fun part1_tall() {
        val input = """
            .#.
            #.#
            .#.
            ...
            ...
            ##.
            ##.
        """.trimIndent()
        assertEquals(1L, Day03.part1(input))
    }

    @Test
    fun part2_sample1() {
        val input = """
            #...#
            .....
            .....
            .....
            #...#
        """.trimIndent()
        assertEquals(1L, Day03.part2(input))
    }

    @Test
    fun part2_sample2() {
        val input = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent()
        assertEquals(1L, Day03.part2(input))
    }

    @Test
    fun part2_sample3() {
        val input = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent()
        assertEquals(1L, Day03.part2(input))
    }

    @Test
    fun part2_sample4() {
        val input = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent()
        assertEquals(1L, Day03.part2(input))
    }

    @Test
    fun part2_sample5() {
        val input = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
        """.trimIndent()
        assertEquals(6L, Day03.part2(input))
    }

    @Test
    fun part2_sample6() {
        val input = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent()
        assertEquals(6L, Day03.part2(input))
    }

    @Test
    fun part2_sample7() {
        val input = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent()
        assertEquals(5L, Day03.part2(input))
    }

    @Test
    fun part2_sample8() {
        val input = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent()
        assertEquals(196L, Day03.part2(input))
    }

    @Test
    fun part2_wide() {
        val input = """
            .#...##
            #.#..##
            .#.....
        """.trimIndent()
        assertEquals(2L, Day03.part2(input))
    }

    @Test
    fun part2_tall() {
        val input = """
            .#.
            #.#
            .#.
            ...
            ...
            ##.
            ##.
        """.trimIndent()
        assertEquals(2L, Day03.part2(input))
    }

    @Test
    fun `ignores a trailing newline`() {
        assertEquals(1L, Day03.part1("##\n##\n"))
        assertEquals(1L, Day03.part2("##\r\n##\r\n"))
        assertEquals(0L, Day03.part1("\n"))
    }

    @Test
    fun `rejects rows of different widths`() {
        // A short first row used to hide the square in the last column.
        val shortFirstRow = """
            #.
            .#
            #.#
            ...
            #.#
        """.trimIndent()
        assertFailsWith<IllegalArgumentException> { Day03.part1(shortFirstRow) }
        assertFailsWith<IllegalArgumentException> { Day03.part2("#.#\n...\n#.") }
    }

    @Test
    fun `rejects an unknown cell`() {
        assertFailsWith<IllegalArgumentException> { Day03.part1("#.#\n.X.\n#.#") }
        assertFailsWith<IllegalArgumentException> { Day03.part2("#.#\n. .\n#.#") }
    }
}
