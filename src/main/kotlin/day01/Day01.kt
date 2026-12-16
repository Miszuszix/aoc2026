package day01

import utils.readInput

fun part1(lines: List<String>): Long {
    val counts = mutableMapOf<String, Long>()
    for (number in lines) {
        counts[number] = counts.getOrDefault(number, 0) + 1
    }

    val result = counts.entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
        .fold(1L) { acc, key -> acc * key.toLong() }

    return result
}

fun part2(lines: List<String>): Long {
    val counts = mutableMapOf<String, Long>()
    for (number in lines) {
        counts[number] = counts.getOrDefault(number, 0) + 1
    }

    val result = counts.entries
        .sortedByDescending { it.value }
        .takeLast(3)
        .map { it.key }
        .fold(1L) { acc, key -> acc * key.toLong() }

    return result
}

fun main() {
    val lines = readInput(1)
    println("Part 1: ${part1(lines)}")
    println("Part 2: ${part2(lines)}")
}