fun main(){
    val dailySteps : List<Int> = listOf(2000, 4000, 10000, 15000, 2000, 20000, 3400)
    var stepsSum = 0
    for(step in dailySteps){
        stepsSum += step
    }
    println("Total steps: $stepsSum")

    var i = 0
    while(i<dailySteps.size){
        if(dailySteps[i]>10000){
            println(dailySteps[i+1])
            break
        }
        i++
    }
}