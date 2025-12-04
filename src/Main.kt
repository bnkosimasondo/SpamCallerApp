fun main() {
    print("Enter two numbers separated by a space: ")
    val numbers = readlnOrNull()?.split(' ')
    if (numbers == null || numbers.size != 2) {
        println("Error! Invalid number input.")
        return
    }

    val first = numbers[0].toDoubleOrNull()
    val second = numbers[1].toDoubleOrNull()

    if (first == null || second == null) {
        println("Error! Invalid number input.")
        return
    }

    print("Enter an operator (+, -, *, /): ")
    val operator = readlnOrNull()

    if (operator == null || operator.length != 1 || operator[0] !in "+-*/") {
        println("Error! operator is not correct")
        return
    }

    val op = operator[0]

    val result = when (op) {
        '+' -> first + second
        '-' -> first - second
        '*' -> first * second
        '/' -> {
            if (second == 0.0) {
                println("Error! Division by zero is not allowed.")
                return
            }
            first / second
        }
        else -> throw IllegalStateException("Invalid operator. This should not happen.")
    }

    println("$first $op $second = $result")
}
