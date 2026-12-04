package days

class Day04 : Day(4) {

    override fun solvePartOne(inputString: String): Any {
        return inputString.lines().sumOf { minInstructionsForBarcode(it) }
    }

    override fun solvePartTwo(inputString: String): Any {
        return minInstructionsForBarcode(inputString.replace("\r", "").replace("\n", ""))
    }

    private fun minInstructionsForBarcode(barcode: String): Int {
        val colourByIndex: Map<Int, Char> = barcode.mapIndexed { i, c -> Pair(i, c) }.filter { it.second != '?' }.toMap()
        for (repeatLength in 1..barcode.length) {
            if (isRepeatLengthValid(colourByIndex, repeatLength)) {
                return repeatLength
            }
        }

        throw IllegalStateException("Result not found for barcode: $barcode")
    }

    private fun isRepeatLengthValid(colourByIndex: Map<Int, Char>, repeatLength: Int): Boolean {
        val instructionColours: MutableMap<Int, Char> = mutableMapOf()

        colourByIndex.entries.forEach { entry ->
            val keyModLength: Int = entry.key % repeatLength
            if (!instructionColours.containsKey(keyModLength)) {
                instructionColours[keyModLength] = entry.value
            } else if (instructionColours[keyModLength] != entry.value) {
                return false
            }
        }

        return true
    }
}

fun main() {
    val day = Day04()
    println(day.solvePartOneFromFile())
    println(day.solvePartTwoFromFile())
}
