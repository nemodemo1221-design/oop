
class BankAccount(
    val accountID: String,
    var balance: Double = 0.0
) {

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited $amount -> New balance: ${balance.toInt()}")
    }

    fun withdraw(amount: Double) {
        if (balance >= amount) {
            balance -= amount
            println("Withdrew $amount -> New balance: ${balance.toInt()}")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }
}

fun main() {

    val account = BankAccount("ACC-101", 1000.0)

    println("Account ${account.accountID} created with balance: ${account.balance.toInt()}")

    account.deposit(500.0)

    account.withdraw(400.0)

    account.withdraw(2000.0)
}
