package org.example.solidPrincipals.openClose

/**
 * This file shows Open Close principal ( OCP ) one of the SOLID principal
 * - OCP says that software entities should be open for extension and close for modification
 * - open for extension means that developers should be able to add new functionality without changing existing one.
 * - close for modification means that existing code should not be modified every time requirement change
 * */


// without OCP
class PaymentProcessor {
    fun process(paymentType: String) {
        if (paymentType === "credit") {
            // process transaction using credit card
        } else if (paymentType === "paypal") {
            // process transaction using Paypal method
        } // here it will violates the condition because if in future if there will any types then
            // it needs to be added in this else if ladder.
    }
}

// with OCP
interface PaymentMethod {
    fun pay()
}

class CreditCardPayment: PaymentMethod {
    override fun pay() {
        println("Pay using Credit card")
    }
}

class PaypalPayment: PaymentMethod {
    override fun pay() {
        println("Pay using Paypal")
    }
}

// Here, if any other method will add in future then create a class implement it with interface and override pay method.

class PaymentProcess {
    fun process(payment: PaymentMethod) {
        payment.pay()
    }
}

fun main() {

}