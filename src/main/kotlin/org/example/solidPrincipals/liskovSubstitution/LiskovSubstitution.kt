package org.example.solidPrincipals.liskovSubstitution

/*
* This file shows Liskov Substitution principal ( LSP ) one of the SOLID principal
* - LSP says that object of super class should be replaceable by object of its subclass without breaking the application.
* - also Functions that use pointers or references to base classes must be able to use objects of derived classes
*        without knowing it.
* */

/*
* getColor(color: Green) is not following LSP.
* */
//fun getColor(color: Green) {
//    color.getColor(); // always print "Green". also it is not knowing its derived class.
//}

// without LSP
open class Green {
    open fun getColor() {
        println("Green")
    }
}

class Blue : Green() {
    override fun getColor() {
        println("Blue")
    }
}

fun main(args: Array<String>) {
    val green: Green = Blue()
    green.getColor() // Output: Blue
    /**
     * here, you're assigning subclass object(Blue) to superclass reference(Green). so the object is expected to behave
     * like Green, but it behaves like a Blue.
     *
     * Here, LSP violates, If the consumer of the Green class expects it to always print "Green", then substituting it
     * wih "Blue" violates this expectation.
     * This means Blue is not a proper substitution for Green, hence violating LSP.
     *
     * now, If `getColor()` needs to be overridden by Blue then use Abstract class or Interface.
     * */

    val blueColor: IColor = BlueColor()
    println(blueColor.getColor())

    val greenColor: IColor = GreenColor()
    println(greenColor.getColor())
}


// with LSP
interface IColor {
    fun getColor(): String
}

class GreenColor : IColor {
    override fun getColor() = "Green"
}

class BlueColor : IColor {
    override fun getColor() = "Blue"
}

/*
* Reference: https://stackoverflow.com/questions/56860/what-is-an-example-of-the-liskov-substitution-principle
* */
