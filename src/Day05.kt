sealed interface Button {
    data class Append(val value: Int) : Button {
        override fun apply(number: Int): Int {
            return ("$number" + value).toInt()
        }
    }

    data class Multiply(val value: Int) : Button {
        override fun apply(number: Int): Int {
            return number * value
        }
    }

    data class Divide(val value: Int) : Button {
        override fun apply(number: Int): Int {
            return number / value
        }
    }

    data class Replace(val a: Int, val b: Int) : Button {
        override fun apply(number: Int): Int {
            return number.toString().replace(a.toString(), b.toString()).toInt()
        }
    }

    class Oct() : Button {
        override fun apply(number: Int): Int {
            if(number == 0) return 0
            var remainder = number
            var result = ""
            while (remainder > 0) {
                result = (remainder % 8).toString() + result
                remainder /= 8
            }
            return result.toInt()
        }
    }

    class Backspace() : Button {
        override fun apply(number: Int): Int {
            val numberS = number.toString()
            if (numberS.length < 2)
                return 0
            return numberS.substring(0, numberS.length - 1).toInt()
        }
    }

    fun apply(number: Int): Int
}

fun sumAllReachableNumbers3Press(instruction: List<Button>): Int {
    val eligibleNumbers = mutableSetOf<Int>(0)

    (1 .. 3).forEach { i ->
        eligibleNumbers.toSet().forEach { number ->
            instruction.forEach { button ->
                eligibleNumbers.add(button.apply(number))
            }
        }
    }

    return eligibleNumbers.sum()
}

fun sumAllReachableNumbers4Digit(instruction: List<Button>): Int {
    val eligibleNumbers = mutableSetOf<Int>(0)
    var setSize = 1

    (1 .. Integer.MAX_VALUE).forEach { i ->
        eligibleNumbers.toSet().forEach { number ->
            instruction.forEach { button ->
                val result = button.apply(number)
                if(result < 10000) {
                    eligibleNumbers.add(result)
                }
            }
        }
        val newSetSize = eligibleNumbers.size
        if(newSetSize == setSize) {
            return eligibleNumbers.sum()
        } else {
            setSize = newSetSize
        }
    }

    return 0
}

fun main() {
    val lines = readInput("day05.txt")

    val instructions = lines.first().split(" ")
        .map { i ->
            when {
                i.contains("*") -> Button.Multiply(i[2].digitToInt())
                i.contains("/") -> Button.Divide(i[2].digitToInt())
                i.contains("->") -> Button.Replace(i[1].digitToInt(), i[4].digitToInt())
                i == "[oct]" -> Button.Oct()
                i == "[bksp]" -> Button.Backspace()
                else -> Button.Append(i[1].digitToInt())
            }
        }

    println(sumAllReachableNumbers3Press(instructions))
    println(sumAllReachableNumbers4Digit(instructions))
}