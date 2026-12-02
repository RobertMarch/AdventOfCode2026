package days

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class Day02Test {

    private var daySolver: Day02 = Day02()

    @TestFactory
    fun testPartOneExamples() = listOf(
        "roygbv" to 11L,
        "vbgyor" to 30L,
        "vvvvvv" to 35L,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartOne(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartOne() {
        val result = daySolver.solvePartOneFromFile()

        assertEquals(3577L, result)
    }

    @TestFactory
    fun testPartTwoExamples() = listOf(
        "rybryb" to 32L,
        "vrvbvg" to 33L,
        "groovyyoyo" to 55L,
        "roygbvroygbvroygbv" to 103L,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartTwo(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartTwo() {
        val result = daySolver.solvePartTwoFromFile()

        assertEquals(5947L, result)
    }
}