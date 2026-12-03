package days

import point.Point2D
import utils.ParsingUtils
import kotlin.math.max

class Day03 : Day(3) {

    /**
     * Iterate through every possible grid aligned square, checking if all 4 corners have trees.
     */
    override fun solvePartOne(inputString: String): Any {
        val trees: Set<Point2D> = ParsingUtils.parseGridToMap(inputString) { if (it == '#') 1 else null }.keys
        val maxX: Long = trees.maxOf { it.x }
        val maxY: Long = trees.maxOf { it.y }
        val maxSquareSize: Long = max(maxX, maxY)

        var squareCount: Long = 0

        for (startX in 0..<maxX) {
            for (startY in 0..<maxY) {
                if (!trees.contains(Point2D(startX, startY))) {
                    continue
                }
                for (squareSize in  1..maxSquareSize) {
                    val corners: Set<Point2D> = setOf(
                        Point2D(startX, startY),
                        Point2D(startX, startY + squareSize),
                        Point2D(startX + squareSize, startY),
                        Point2D(startX + squareSize, startY + squareSize),
                    )
                    if (trees.containsAll(corners)) {
                        squareCount++
                    }
                }
            }
        }
        return squareCount
    }

    /**
     * Iterate through all pairs of trees and check perpendicular directions to find possible squares.
     */
    override fun solvePartTwo(inputString: String): Any {
        val trees: Set<Point2D> = ParsingUtils.parseGridToMap(inputString) { if (it == '#') 1 else null }.keys

        val squaresSeen: MutableSet<Set<Point2D>> = mutableSetOf()

        // Create list of trees for fixed iteration order
        val treeList: List<Point2D> = trees.toList()
        for (firstPointIndex in treeList.indices) {
            val firstPoint: Point2D = treeList[firstPointIndex]
            for (secondPointIndex in treeList.indices.filter { it > firstPointIndex }) {
                val secondPoint: Point2D = treeList[secondPointIndex]

                val edgeVector: Point2D = secondPoint.minus(firstPoint)
                val rotatedEdgeVector = Point2D(edgeVector.y, -edgeVector.x)

                val thirdPoint: Point2D = firstPoint.plus(rotatedEdgeVector)
                if (!trees.contains(thirdPoint)) {
                    continue
                }
                val fourthPoint: Point2D = secondPoint.plus(rotatedEdgeVector)
                if (!trees.contains(fourthPoint)) {
                    continue
                }
                squaresSeen.add(setOf(firstPoint, secondPoint, thirdPoint, fourthPoint))
            }
        }
        return squaresSeen.size
    }
}

fun main() {
    val day = Day03()
    println(day.solvePartOneFromFile())
    println(day.solvePartTwoFromFile())
}
