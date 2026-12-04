package days

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class Day04Test {

    private var daySolver: Day04 = Day04()

    @TestFactory
    fun testPartOneExamples() = listOf(
        "rgbrgbrgbr" to 3,
        "?rv" to 2,
        "rgbrgbrgbr\n" +
                "?rv\n" +
                "o??v???y\n" +
                "??bg?v??\n" +
                "??b?????\n" +
                "???" to 16,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartOne(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartOne() {
        val result = daySolver.solvePartOneFromFile()

        assertEquals(8046, result)
    }

    @TestFactory
    fun testPartTwoExamples() = listOf(
        "rro??\n" +
                "?g\n" +
                "?g???\n" +
                "??r?????\n" +
                "??g?\n" +
                "??\n" +
                "yy?v?o\n" +
                "???v\n" +
                "b?g??\n" +
                "?y??v?or\n" +
                "????r?o\n" +
                "??\n" +
                "?????\n" +
                "?r??v?r" to 16,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartTwo(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartTwo() {
        val result = daySolver.solvePartTwoFromFile()

        assertEquals(1855, result)
    }
}