package days

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class Day05Test {

    private var daySolver: Day05 = Day05()

    @TestFactory
    fun testPartOneExamples() = listOf(
        "[9] [*9] [/2] [1->9] [oct] [bksp]" to 4268L,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartOne(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartOne() {
        val result = daySolver.solvePartOneFromFile()

        assertEquals(23815L, result)
    }

    @TestFactory
    fun testPartTwoExamples() = listOf(
        "[9] [*9] [/2] [1->9] [oct] [bksp]" to 35332647L,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartTwo(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartTwo() {
        val result = daySolver.solvePartTwoFromFile()

        assertEquals(38437889L, result)
    }
}