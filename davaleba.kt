package com.example.davalebamate

open class Account (val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }
    fun deposit(amount: Double) {
        if (amount>0) {
            balance += amount
            println("depoziti shesrulda")
        } else {
            println("tanxa unda iyos nulze meti")
        }
    }

    open fun withdraw (amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("tanxa gamoatnilia")
        }
            else {
                println("ar gaqvt sakmarisi tanxa")
        }


    }

    fun printInfo(){
        println("angarishis nomeri: $accountNumber, angarishis mflobeli: $ownerName, balansi: $balance")
    }
}


class SavingsAccount (accountNumber: String, ownerName: String) : Account (accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500){
            println("danazogebis angarishidan 500-ze metis gamotana ar sheidzleba")}
        else {
            super.withdraw(amount)
        }

    }

}

class VIPAccount (accountNumber: String, ownerName: String, val transactionFee: Double = 2.0):
    Account(accountNumber,ownerName) {
    override fun withdraw(amount: Double) {
        val total = amount + transactionFee
        if (getBalance() >= total) {
            super.withdraw(total)
             }

            else {
                println("arasakmarisi tanxa")
            }

    }
}

fun main (){
    val acc1 = SavingsAccount("S101", "giorgi g.")
    val acc2 = VIPAccount("V202", "mariami a.")

    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

}