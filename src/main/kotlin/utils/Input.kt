package utils

import java.io.File

fun readInput(day: Int, test: Boolean = false): List<String> {
    val name = "day%02d".format(day)
    val suffix = if (test) "_test" else ""

    return File("inputs/$name/$name$suffix.txt").readLines()
}


fun String.ints(): List<Int> =
    Regex("""-?\d+""").findAll(this).map { it.value.toInt() }.toList()

fun List<String>.blocks(): List<List<String>> =
    joinToString("\n").split("\n\n").map { it.lines() }