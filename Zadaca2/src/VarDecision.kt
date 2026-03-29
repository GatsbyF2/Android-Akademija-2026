sealed class VarDecision{
    object GoalValid : VarDecision()
    data class Penalty(val reason: String) : VarDecision()
    data class RedCard(val player: String) : VarDecision()
}