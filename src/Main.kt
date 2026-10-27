interface ProgressPrinciple{
    val progressText: String
    fun printProgressBar()
}

data class Question<T>(
    val question: String,
    val answer: T,
    val difficulty: Difficulty
)

enum class Difficulty{
    EASY,MEDIUM,HARD
}

class Quiz: ProgressPrinciple{
    val question1 = Question<String>("Quoth the raven ___", "nevermore", Difficulty.MEDIUM)
    val question2 = Question<Boolean>("The sky is green. True or false", false, Difficulty.EASY)
    val question3 = Question<Int>("How many days are there between full moons?", 28, Difficulty.HARD)
    override val progressText: String
        get() = "${answered} of ${totalQuestion} answered"


    override fun printProgressBar(){
        repeat(Quiz.answered){print("▓")}
        repeat(Quiz.totalQuestion){print("▒")}
        println()
        println(progressText)
    }

    companion object StudentProgress{
        val totalQuestion = 10
        var answered = 3
    }


    fun printQuiz() {
        question1.let {
            println(it.question)
            println(it.answer)
            println(it.difficulty)
        }
        println()
        question2.let {
            println(it.question)
            println(it.answer)
            println(it.difficulty)
        }
        println()
        question3.let {
            println(it.question)
            println(it.answer)
            println(it.difficulty)
        }
        println()
    }
}
fun main() {
    val quiz = Quiz()
    quiz.printQuiz()
}