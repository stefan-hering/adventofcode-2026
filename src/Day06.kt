import kotlin.math.sqrt

typealias GridConnections = List<Pair<Int, List<Int>>>

// ended up being a mess, there has to be an easier way
fun buildGrid(connections: GridConnections): Array<IntArray> {
    val maxConnections = mutableMapOf<Int, Int>()
    fun MutableMap<Int, Int>.countConnection(key: Int, count: Int = 1) {
        compute(key) { _, v ->
            when {
                v == null -> count
                else -> v + count
            }
        }
    }

    connections.forEach { c ->
        maxConnections.countConnection(c.first, c.second.size)
        c.second.forEach { maxConnections.countConnection(it) }
    }

    val corners = maxConnections.filter {
        it.value == 2
    }.keys.toList()

    val fullConnections = connections.flatMap { c ->
        c.second.map {
            listOf(c.first, it)
        }
    }.flatMap {
        listOf(it[0] to it[1], it[1] to it[0])
    }.groupBy { it.first }
        .mapValues { it.value.map { it.second } }

    val start = corners[2] // chosen by trial and error
    val gridSize = sqrt(fullConnections.size.toDouble()).toInt()
    val grid = Array<IntArray>(gridSize) { IntArray(gridSize) }
    grid[0][0] = start
    val usedConnections = mutableSetOf<Int>()
    usedConnections.add(start)

    var gridFull = false
    while (!gridFull) {
        gridFull = true
        for (i in 0..<gridSize) {
            for (j in 0..<gridSize) {
                if (grid[i][j] == 0) {
                    gridFull = false
                    // left and right border
                    if(i > 0 && (j == 0 || j == gridSize - 1)) {
                        fullConnections.get(grid[i - 1][j])
                            ?.filter { fullConnections.get(it)?.size?.let { it <= 3 } ?: false
                                    && ! usedConnections.contains(it)}
                            ?.let {
                                usedConnections.add(it[0])
                                grid[i][j] = it[0]
                            }
                    }
                    // upper border
                    else if((i == 0 || i == gridSize - 1) && j > 0) {
                        fullConnections.get(grid[i][j - 1])
                            ?.filter { fullConnections.get(it)?.size?.let { it <= 3 } ?: false
                                    && ! usedConnections.contains(it) }
                            ?.let {
                                usedConnections.add(it[0])
                                grid[i][j] = it[0]
                            }
                    }

                    else {
                        val above = fullConnections.get(grid[i - 1][j])
                        val left = fullConnections.get(grid[i][j - 1])

                        grid[i][j] = above
                            ?.filter { left?.contains(it) ?: false && ! usedConnections.contains(it) }
                            ?.firstOrNull() ?: 0

                        usedConnections.add(grid[i][j])
                    }
                }
            }
        }
    }


    return grid
}

fun part2(grid: Array<IntArray>) {
    for(i in grid.indices) {
        for (j in grid[0].indices) {
            if(grid[i][j] < 4 || grid[i][j] == 2026) {
                println("""${grid[i][j]}: $i + $j""")
                // 27 4
                // 47 30

                // 14 13
                // 34 39
            }
        }
    }
}

fun main() {
    val lines = readInput("day06.txt")

    val connections: List<Pair<Int, List<Int>>> =
        lines.map { it.split("-") }
            .map { it[0].toInt() to it[1].split(",").map { it.toInt() } }

    val grid = buildGrid(connections)
    println(grid[grid.size / 2][grid.size / 2])

    part2(grid)
}