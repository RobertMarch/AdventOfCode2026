package utils

import point.Point2D
import java.util.function.Function

object ParsingUtils {

    fun splitByEmptyLines(inputString: String): List<String> {
        return inputString.replace("\r", "").split("\n\n")
    }

    fun <T> parseGridToMap(inputString: String, mappingFunction: Function<Char, T>): Map<Point2D, T> {
        val resultMap: MutableMap<Point2D, T> = mutableMapOf()

        inputString.lines().mapIndexed { yIndex, line ->
            line.mapIndexed { xIndex, char ->
                val mappedValue: T = mappingFunction.apply(char)
                if (mappedValue != null) {
                    resultMap[Point2D(xIndex.toLong(), yIndex.toLong())] = mappedValue
                }
            }
        }

        return resultMap;
    }
}