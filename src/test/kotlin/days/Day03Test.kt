package days

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory

class Day03Test {

    private var daySolver: Day03 = Day03()

    @TestFactory
    fun testPartOneExamples() = listOf(
        "#...#\n" +
                ".....\n" +
                ".....\n" +
                ".....\n" +
                "#...#" to 1L,
        ".#..#\n" +
                ".....\n" +
                ".....\n" +
                ".#..#\n" +
                "....." to 1L,
        ".....\n" +
                ".....\n" +
                ".##..\n" +
                ".##..\n" +
                "....." to 1L,
        "#.###\n" +
                ".##.#\n" +
                "##.##\n" +
                ".#.#.\n" +
                ".##.#" to 1L,
        "#..#\n" +
                ".##.\n" +
                ".##.\n" +
                "#..#" to 2L,
        "#...#\n" +
                ".....\n" +
                "..#.#\n" +
                ".....\n" +
                "#.#.#" to 2L,
        "#.#.#\n" +
                ".....\n" +
                "#.#.#\n" +
                ".....\n" +
                "#.#.#" to 5L,
        "#####\n" +
                "#####\n" +
                "#####\n" +
                "#####\n" +
                "#####" to 30L,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartOne(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartOne() {
        val result = daySolver.solvePartOneFromFile()

        assertEquals(322L, result)
    }

    @TestFactory
    fun testPartTwoExamples() = listOf(
        "#...#\n" +
                ".....\n" +
                ".....\n" +
                ".....\n" +
                "#...#" to 1,
        ".#...\n" +
                "....#\n" +
                ".....\n" +
                "#....\n" +
                "...#." to 1,
        "..#..\n" +
                ".....\n" +
                "#...#\n" +
                ".....\n" +
                "..#.." to 1,
        "....#..\n" +
                ".......\n" +
                "#......\n" +
                ".......\n" +
                "......#\n" +
                ".......\n" +
                "..#...." to 1,
        "#..#..#\n" +
                ".......\n" +
                ".......\n" +
                "#..#..#\n" +
                ".......\n" +
                ".......\n" +
                "#..#..#" to 6,
        "..#....\n" +
                "....#..\n" +
                ".#....#\n" +
                "...#...\n" +
                "#....#.\n" +
                "..#....\n" +
                "....#.." to 6,
        "#.###\n" +
                ".##.#\n" +
                "##.##\n" +
                ".#.#.\n" +
                ".##.#" to 5,
        "#######\n" +
                "#######\n" +
                "#######\n" +
                "#######\n" +
                "#######\n" +
                "#######\n" +
                "#######" to 196,
    ).map { (input, expected) ->
        DynamicTest.dynamicTest("when input is $input then answer should be $expected") {
            val result = daySolver.solvePartTwo(input)

            assertEquals(expected, result)
        }
    }

    @Test
    fun solvePartTwo() {
        val result = daySolver.solvePartTwoFromFile()

        assertEquals(1281, result)
    }
}