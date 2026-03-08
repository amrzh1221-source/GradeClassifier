fun main() {
    // Variable representing student's score
    val score = 85

    // Classify the grade using control flow
    val grade = when (score) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        else -> "F"
    }

    // Print the result
    println("Student Score: $score")
    println("Grade: $grade")
}