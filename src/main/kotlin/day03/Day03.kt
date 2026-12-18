package day03

import utils.Point
import utils.at
import utils.corners
import utils.readInput

fun part1(lines: List<String>): Int {
    var sum = 0
    for (row in lines.indices) {
        for (col in lines[row].indices) {
            var side = 1
            while (true) {
                val charsInCorners = corners(Point(row, col), side).map { lines.at(it) }
                if (null in charsInCorners) break
                val isValidSquare = charsInCorners.all { it == '#' }
                if (isValidSquare) sum++
                side++
            }
        }
    }
    return sum
}

fun part2(lines: List<String>): Int {
    return 0
}

fun main() {
    val lines = readInput(3, false)
    println("Part 1: ${part1(lines)}")
    println("Part 2: ${part2(lines)}")
}