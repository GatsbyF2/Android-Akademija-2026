import kotlin.properties.Delegates

fun main(){
    fun String.announce() = println("FIFA Introduction: $this")
    "Welcome to WorldCup Finals".announce()

    val croatiaSquad = mutableListOf(
        Player("Martin Baturina", "MF"),
        Player("Igor Matanović", "FW")
    )

    croatiaSquad[0].kitNumber = "20"

    var score by Delegates.observable(0){
        _, oldValue, newValue -> println("Result $oldValue -> $newValue")
    }

    fun callVAR(
        decision: VarDecision,
        action: (VarDecision)->Unit
    ){
        println("VAR is making a decision...")
        action(decision)
    }

    callVAR(
        VarDecision.Penalty("Handball")
    ){
        decision -> when(decision){
            is VarDecision.Penalty -> {
                println("Decision: Penalty! Reason: ${decision.reason}")
                score++;
            }
        is VarDecision.RedCard -> println("Decision: Red Card! Reason: ${decision.player}")
        VarDecision.GoalValid -> println("Decision: Goal!")
        }
    }
    val goals = listOf(
        Goal("Marco Pašalić", 20),
        Goal("Luka Modrić", 65),
        Goal("Martin Baturina", 88)
    )

    val lateGoal = goals.find {it.minute>80}
    println("Late Goal: ${lateGoal?.scorer} in ${lateGoal?.minute} minute")


}



interface MatchParticipant{
    fun performAction()
}

abstract class WorldCupParticipant(val name: String) : MatchParticipant

class Player(
    name: String,
    val position: String
) : WorldCupParticipant(name) {
    lateinit var kitNumber: String
    var playersSponsor: String? = null
    override fun performAction() {
        println("$name($position) takes a shot on target")
    }
}

data class Goal(
    val scorer: String,
    val minute: Int
)

sealed class VarDecision{
    object GoalValid : VarDecision()
    data class Penalty(val reason: String) : VarDecision()
    data class RedCard(val player: String) : VarDecision()
}