import BankAccount.Companion.totalBankAccounts

object TransactionLogger{
    fun log(message : String){
        println(message)
    }
}

class BankAccount(
    number : String
){
    init{
        totalBankAccounts++;
    }

    var balance = 0.0
    fun Deposit(amount : Double){
        balance += amount
        TransactionLogger.log("Deposit: $amount, New Balance: $balance")
    }
    fun Withdraw(amount : Double){
        if(amount>balance){
            TransactionLogger.log("Insufficient balance: $balance")
            return
        }
        balance -= amount
        TransactionLogger.log("Withdraw: $amount, New Balance: $balance")
    }

    companion object{
        var totalBankAccounts : Int = 0
    }
}

fun main(){
    println("First Bank Account\n")
    val bankAccount1 = BankAccount("1234")
    bankAccount1.Deposit(5.0)
    bankAccount1.Withdraw(3.0)

    println("Second Bank Account\n")
    val bankAccount2 = BankAccount("1242334")
    bankAccount2.Deposit(5.0)
    bankAccount2.Withdraw(6.0)

    println("Total Bank Accounts: $totalBankAccounts")
}