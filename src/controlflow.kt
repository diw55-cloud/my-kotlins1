fun main(args: Array<String>) {
    print("Enter marks: ")

    val marks = readLine()?.toIntOrNull()

    if (marks == null) {
        println("Invalid input")
        return
    }

    if (marks in 90..100) {
        println("Distinction")
    } else if (marks in 80..89) {
        println("Credit")
    } else if (marks in 70..79) {
        println("Pass")
    } else {
        println("Fail")
    }
}