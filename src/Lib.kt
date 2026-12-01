
fun readInput(file: String) =
    String.Companion::class.java
        .getResourceAsStream("/" + file)
        ?.bufferedReader()
        ?.readLines()
        ?.filter { it.isNotEmpty() }
        ?: error("Cannot read input")