

val colors = listOf('r','o', 'y', 'g', 'b', 'v')

fun countDistance(path: String): Int {
    var currentPosition = 0
    var iteration = 0

    for (c in path) {
        var nextPosition = iteration * 6 + colors.indexOf(c)

        if(nextPosition <= currentPosition) {
            iteration++
            nextPosition += colors.size
        }

        currentPosition = nextPosition
    }

    return currentPosition
}

// will only work if all letters are present, should've just sorted
fun maxDistance(path: String) =
    path.toCharArray()
        .groupBy { it }
        .map { it.key to it.value.size * 6 }
        .fold(0) { acc, value -> acc + value.second } - 5

fun main() {
    println(countDistance(readInput("day02.txt").first()))
    println(maxDistance(readInput("day02.txt").first()))
}