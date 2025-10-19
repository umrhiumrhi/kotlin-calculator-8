package calculator

class Calculator {
    private val delimiterCandidateList: MutableList<String> = mutableListOf(",", ":")
    private val splitPattern = Regex("[^0-9]+")

    fun calculate(input: String): Int {
        if (input.isBlank() || input.isEmpty()) return 0
        return 0
    }
}