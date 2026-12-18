package utils

data class Point(val r: Int, val c: Int) {
    operator fun plus(o: Point) = Point(r + o.r, c + o.c)
}

val DIRS = listOf(Point(-1, 0), Point(0, 1), Point(1, 0), Point(0, -1))

fun corners(point: Point, side: Int): List<Point> {
    val r = point.r
    val c = point.c
    return listOf(Point(r, c), Point(r + side, c), Point(r, c + side), Point(r + side, c + side))
}

fun List<String>.at(p: Point): Char? = getOrNull(p.r)?.getOrNull(p.c)