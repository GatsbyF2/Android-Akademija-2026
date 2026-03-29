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