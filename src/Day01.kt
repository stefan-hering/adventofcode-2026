



fun findGizmos(input: List<Int>, sort: Comparator<MutableMap.MutableEntry<Int,Int>>): Int {
    val counts = mutableMapOf<Int, Int>()

    input.forEach {
        counts.put(it, (counts.get(it) ?: 0) + 1)
    }

    return counts.entries
        .sortedWith(sort)
        .take(3)
        .fold(1) { acc, value -> acc * value.key }
}

fun main() {
    val parts = readInput("day01.txt")
        .map { it.toInt() }

    println(findGizmos(parts,
        Comparator.comparing { it.value * -1 }
    ))
    println(findGizmos(parts,
        Comparator.comparing { it.value }
    ))
}