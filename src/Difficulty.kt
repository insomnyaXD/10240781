enum class Difficulty {
    EASY,
    MEDIUM,
    HARD;

    fun describe(): String {
        return when (this) {
            Difficulty.EASY -> "Легкий режим"
            Difficulty.MEDIUM -> "Средний режим"
            Difficulty.HARD -> "Сложный режим"
        }
    }
}