fun main(){
    var username = readln()

    println("$username is valid: ${IsValidUsername(PrepareUsername(username))}")

    Testing()

}
fun Testing(){
    var username1 = " Joe_doe123 "
    var username2 = "a"
    var username3 = "JKSF ALJSKFSAF      "
    var username4 = "12 3John"

    println("$username1 is valid: ${IsValidUsername(PrepareUsername(username1))}")
    println("$username2 is valid: ${IsValidUsername(PrepareUsername(username2))}")
    println("$username3 is valid: ${IsValidUsername(PrepareUsername(username3))}")
    println("$username4 is valid: ${IsValidUsername(PrepareUsername(username4))}")

}
fun PrepareUsername(username: String) : String {
    return username.trim().lowercase()
}
fun IsValidUsername(username: String) : Boolean {
    return username.length in 5..15 &&
            username.isNotBlank() &&
            username.first().isLetter() &&
            username.all { it.isLetterOrDigit() || it == '_' } &&
            !username.contains(' ')
}