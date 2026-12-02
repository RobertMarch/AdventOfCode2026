package days

import utils.ParsingUtils

class Day02 : Day(2) {

    /**
     * Colour ordering - 'r' is at end for part 2 solution
     */
    private val colourIndexes: Map<Char, Int> = mapOf(
        Pair('o', 1),
        Pair('y', 2),
        Pair('g', 3),
        Pair('b', 4),
        Pair('v', 5),
        Pair('r', 6),
    )

    override fun solvePartOne(inputString: String): Any {
        return calculateDistance(inputString.toList())
    }

    override fun solvePartTwo(inputString: String): Any {
        return solvePartTwoEfficiently(inputString)
    }

    /**
     * Initial basic implementation of solution - would likely slow down for very large inputs
     */
    fun solvePartTwoNaively(inputString: String): Any {
        val sortedInput: List<Char> = inputString.toList().sortedByDescending { colourIndexes[it]!! }

        return calculateDistance(sortedInput)
    }

    /**
     * More efficient O(N) time solution - for the size of example and puzzle inputs this is not any quicker
     */
    fun solvePartTwoEfficiently(inputString: String): Any {
        val colourCountMap: Map<Char, Int> = ParsingUtils.countItemsIntoMap(inputString.toList())
        val uniqueColours: List<Char> = colourCountMap.keys.sortedByDescending { colourIndexes[it] }

        val distanceFromUniqueColours: Long = calculateDistance(uniqueColours)
        val distanceFromRepeatColours: Int = colourCountMap.values.sumOf { (it - 1) * 6 }
        return distanceFromUniqueColours + distanceFromRepeatColours
    }

    private fun calculateDistance(instructions: List<Char>): Long {
        var currentPosition: Char = 'r'
        var total: Long = 0

        for (c in instructions) {
            val distance: Int = colourIndexes[c]!! - colourIndexes[currentPosition]!!
            total += if (distance > 0) distance else distance + 6
            currentPosition = c
        }
        return total
    }
}

fun main() {
    val day = Day02()
    println(day.solvePartOneFromFile())
    println(day.solvePartTwoFromFile())
}
