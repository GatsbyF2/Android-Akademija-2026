fun main(){
    val name = "Name"
    val lastName = "LastName"
    var email : String? = null
    var age: Int? = 20

    println(email?.length ?: 0)

    email = "email123@gmail.com"

    println(email?.length ?: 0)
}