

fun minimumInstructions(barcode: String): Int {
    for(i in barcode.indices) {
        var instructions = barcode.substring(0, i+1)

        var fits = true

        for((j, element) in barcode.withIndex()) {
            when {
                element == '?' -> Unit
                element == instructions[j % instructions.length] -> Unit
                instructions[j % instructions.length] == '?' -> {
                    val index = j % instructions.length
                    instructions = instructions.replaceRange(index, index + 1, element.toString())
                }
                else -> {
                    fits = false
                    break
                }
            }
        }
        if(fits) {
            return i +1
        }
    }
    return barcode.length
}

fun main() {
    val lines = readInput("day04.txt")

    println(lines.map(::minimumInstructions)
        .sum())
    println(minimumInstructions(
        lines.fold(StringBuilder()) { acc, s -> acc.append(s) }.toString()))

}