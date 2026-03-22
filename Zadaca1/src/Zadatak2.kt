import kotlin.random.Random

fun main(){
    var drinkCode = 1
    var drinkPrice = 1
    var drinkName = ""

    var givenMoney = 0

    when(drinkCode){
        1 -> drinkName = "Water"
        2 -> drinkName = "Fanta"
        3 -> drinkName = "OrangeJuice"
        4 -> drinkName = "Coffee"
    }
    if(givenMoney >= drinkPrice){
        println("Your $drinkName is ready! Change: €${givenMoney-drinkPrice}")
    }
    else{
        println("You don't have enough money! €${drinkPrice-givenMoney} more needed")
    }
}