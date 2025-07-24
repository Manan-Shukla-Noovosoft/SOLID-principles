package org.example.solidPrincipals.interfaceSegregation

/**
 * This file shows Interface Segregation principal ( ISP ) one of the SOLID principal
 * - ISP says that no client should be forced to depend on methods that it does not use.
 * - means that break large interfaces into smaller, more specific ones so that classes only implement what they
 *   actually need.
 * */

// without ISP
interface Worker {
    fun eat()
    fun walk()
}

class HumanWorker : Worker {
    override fun eat() { print("Human eating") }
    override fun walk() { print("Human Walking") }
}

class RobotWorker : Worker {
    // Robot can't eat so It doesn't make any sense to define/override eat method inside RobotWorker. It violates ISP.
    override fun eat() { throw Error("Robot worker") }
    override fun walk() { print("Walking") }
}

// with ISP
interface WalkableBird {
    fun walk()
}

interface FlyableBird {
    fun fly()
}

class Parrot: WalkableBird, FlyableBird {
    override fun walk() { print("Parrot can walk") }
    override fun fly() { print("Parrot can Fly") }
}

class Penguin: WalkableBird {
    override fun walk() { print("Penguin can only walk") }
}

fun checkWalkOrNot(bird: WalkableBird) {
    bird.walk();
}

fun main() {
    val parrot = Parrot()
    checkWalkOrNot(parrot);
}