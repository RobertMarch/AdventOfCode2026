package days

class Day05 : Day(5) {

    override fun solvePartOne(inputString: String): Any {
        return solve(inputString, 3)
    }

    override fun solvePartTwo(inputString: String): Any {
        return solve(inputString, Int.MAX_VALUE)
    }

    private fun solve(inputString: String, maxButtonPresses: Int): Long {
        val buttons: List<(Long) -> Long> = inputString.split(" ").map { parseButton(it) }

        val seenOptions: MutableSet<Long> = mutableSetOf(0)

        var currentOptions: List<Long> = listOf(0)
        var buttonPressCount = 0

        while (currentOptions.isNotEmpty()) {
            buttonPressCount++
            if (buttonPressCount > maxButtonPresses) {
                break
            }

            val nextOptions: MutableSet<Long> = mutableSetOf()

            for (option in currentOptions) {
                for (button in buttons) {
                    val nextVal: Long = button.invoke(option)
                    if (seenOptions.contains(nextVal) || nextVal > 9999) {
                        continue
                    }
                    seenOptions.add(nextVal)
                    nextOptions.add(nextVal)
                }
            }
            currentOptions = nextOptions.toList()
        }

        return seenOptions.sum()
    }

    private fun parseButton(buttonString: String): (Long) -> Long {
        val buttonInstruction: String = buttonString.trim('[', ']')
        if (buttonInstruction.matches("""\d""".toRegex())) {
            return { prev: Long -> prev * 10 + buttonInstruction.toInt() }
        }
        if (buttonInstruction.startsWith("*")) {
            return { prev: Long -> prev * buttonInstruction[1].digitToInt() }
        }
        if (buttonInstruction.startsWith("/")) {
            return { prev: Long -> prev / buttonInstruction[1].digitToInt() }
        }
        if (buttonInstruction.matches("""\d->\d""".toRegex())) {
            return { prev: Long -> prev.toString().replace(buttonInstruction[0], buttonInstruction[3]).toLong() }
        }
        if (buttonInstruction == "oct") {
            return { prev: Long -> prev.toString(8).toLong() }
        }
        if (buttonInstruction == "bksp") {
            return { prev: Long -> prev / 10 }
        }
        throw IllegalStateException("Unknown button: $buttonInstruction")
    }
}

fun main() {
    val day = Day05()
    println(day.solvePartOneFromFile())
    println(day.solvePartTwoFromFile())
}
