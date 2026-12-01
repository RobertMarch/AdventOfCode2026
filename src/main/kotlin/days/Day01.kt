package days

class Day01 : Day(1) {

    override fun solvePartOne(inputString: String): Int {
        val supplyCountById: MutableMap<Int, Int> = mutableMapOf()
        inputString.lines()
            .map { it.toInt() }
            .forEach { supplyCountById.compute(it) { _, value -> (value ?: 0) + 1} }

        return supplyCountById.keys.sortedByDescending { supplyCountById[it] }.take(3).reduce { acc, l -> acc * l }
    }

    override fun solvePartTwo(inputString: String): Int {
        val supplyCountById: MutableMap<Int, Int> = mutableMapOf()
        inputString.lines()
            .map { it.toInt() }
            .forEach { supplyCountById.compute(it) { _, value -> (value ?: 0) + 1} }

        return supplyCountById.keys.sortedBy { supplyCountById[it] }.take(3).reduce { acc, l -> acc * l }
    }
}

fun main() {
    val day = Day01()
    println(day.solvePartOneFromFile())
    println(day.solvePartTwoFromFile())
}
