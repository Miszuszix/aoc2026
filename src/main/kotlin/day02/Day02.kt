package day02

import utils.readInput

fun part1(lines: List<String>): Int {
//    val values = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)
//    val program = (listOf('r') + lines.first().toList()).zipWithNext()
//    var result = 0
//    for ((a,b) in program) {
//        val distance = (values.getValue(b) - values.getValue(a)).mod(6)
//        result += if (distance == 0) 6 else distance
//    }
//    return result

    val values = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)
    return (listOf('r') + lines.first().toList()).zipWithNext { a, b ->
        val distance = (values.getValue(b) - values.getValue(a)).mod(6)
        if (distance == 0) 6 else distance
    }.sum()
}

fun part2(lines: List<String>): Int {
    val program = lines.first().toList().groupingBy { it }.eachCount()
    val chars = listOf('r', 'v', 'b', 'g', 'y', 'o').filter { it in program }
    var result = program.values.sumOf {it * 6 - 6}
    result += chars.zipWithNext { a, b ->
        distance(a, b)
    }.sum()
    return result + 6
}

fun distance(from: Char, to: Char): Int {
    val values = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)
    return (values.getValue(to) - values.getValue(from)).mod(6)
}

fun main() {
    val lines = readInput(2, false)
    println("Part 1: ${part1(lines)}")
    println("Part 2: ${part2(lines)}")
}


