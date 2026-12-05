package aoc.days

import kotlin.test.Test
import kotlin.test.assertEquals

class Day04Test {
    @Test
    fun minimumInstructions_sample1() {
        assertEquals(3, Day04.minimumInstructions("rgbrgbrgbr"))
    }

    @Test
    fun minimumInstructions_sample2() {
        assertEquals(2, Day04.minimumInstructions("?rv"))
    }

    @Test
    fun minimumInstructions_sample3() {
        assertEquals(5, Day04.minimumInstructions("o??v???y"))
    }

    @Test
    fun minimumInstructions_sample4() {
        assertEquals(4, Day04.minimumInstructions("??bg?v??"))
    }

    @Test
    fun minimumInstructions_sample5() {
        assertEquals(1, Day04.minimumInstructions("??b?????"))
    }

    @Test
    fun minimumInstructions_sample6() {
        assertEquals(1, Day04.minimumInstructions("???"))
    }

    @Test
    fun part1_samples() {
        val input = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ???
        """.trimIndent()
        assertEquals(16L, Day04.part1(input))
    }

    @Test
    fun minimumInstructions_part2() {
        val input = "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"
        assertEquals(16, Day04.minimumInstructions(input))
    }

    @Test
    fun part2_samples() {
        val input = """
            rro??
            ?g
            ?g???
            ??r?????
            ??g?
            ??
            yy?v?o
            ???v
            b?g??
            ?y??v?or
            ????r?o
            ??
            ?????
            ?r??v?r
        """.trimIndent()
        assertEquals(16L, Day04.part2(input))
    }
}
