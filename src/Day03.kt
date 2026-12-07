import kotlin.math.abs

typealias Grid = List<List<Char>>
typealias Point = Pair<Int, Int>


operator fun Grid.get(point: Point): Char = this.get(point.first).get(point.second)
fun Grid.contains(point: Point): Boolean =
    point.first < this.size && point.second < this.first().size && point.first >= 0 && point.second >= 0

operator fun Point.minus(point: Point): Point = this.first - point.first to this.second - point.second
operator fun Point.plus(point: Point): Point = this.first + point.first to this.second + point.second
fun Point.swap(): Point = this.second to this.first
fun Point.manhattan(other: Point): Int = abs(this.first - other.first) + abs(this.second - other.second)

fun countAlignedSquares(grid: Grid): Int {
    var squares = 0
    for (row in 0 until grid.size - 1) {
        for (column in 0 until grid.first().size - 1) {

            for (row2 in row + 1 until grid.size) {
                val column2 = column + row2 - row
                if (column2 < grid.first().size) {
                    val topLeft = row to column
                    val topRight = row to column2
                    val bottomLeft = row2 to column
                    val bottomRight = row2 to column2

                    if (grid[topLeft] == '#' && grid[topRight] == '#' && grid[bottomRight] == '#' && grid[bottomLeft] == '#') {
                        squares++
                    }
                }
            }

        }
    }

    return squares
}

fun countAllSquares(grid: Grid): Int {
    var squares = 0
    for (row in 0..<grid.size - 1) {
        for (column in 0..<grid.first().size - 1) {
            for (row2 in row..<grid.size) {
                for (column2 in column + 1..<grid.first().size) {
                    val topLeft = row to column
                    val topRight = row2 to column2
                    val diff = topLeft - topRight
                    val bottomLeft = topLeft.first - diff.second to topLeft.second + diff.first
                    // 1 2
                    val bottomRight = topRight.first - diff.second to topRight.second + diff.first
                    // 3 3

                    val manhattan = topLeft.manhattan(topRight)
                    if (manhattan == topRight.manhattan(bottomRight) && manhattan == bottomRight.manhattan(
                            bottomLeft
                        ) && manhattan == bottomLeft.manhattan(topLeft)
                    ) {
                        if (grid.contains(topRight) && grid.contains(bottomRight) && grid.contains(bottomLeft) &&
                            grid[topLeft] == '#' && grid[topRight] == '#' && grid[bottomRight] == '#' && grid[bottomLeft] == '#'
                        ) {
                            squares++
                        }
                    }

                }
            }
        }
    }

    return squares
}

fun main() {
    val lines = readInput("day03.txt")

    val grid = lines.map {
        it.toCharArray().toList()
    }

    println(countAlignedSquares(grid))
    println(countAllSquares(grid))
}