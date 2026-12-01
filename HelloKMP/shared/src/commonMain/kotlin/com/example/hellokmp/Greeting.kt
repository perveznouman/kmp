package com.example.hellokmp

// Shared business logic: written once, used by Android and iOS.
class Greeting {
    fun greet(name: String): String {
        val who = name.trim().ifEmpty { "stranger" }
        return "Hello, $who! This message comes from Kotlin running on ${platformName()} ${deviceFamily()}."
    }
}

class Counter {
    var value: Int = 0
        private set

    fun increment(): Int = ++value
    fun reset() { value = 0 }
}
