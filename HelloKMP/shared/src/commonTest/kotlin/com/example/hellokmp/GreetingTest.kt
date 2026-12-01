package com.example.hellokmp

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GreetingTest {
    @Test
    fun blankNameFallsBackToStranger() {
        assertTrue(Greeting().greet("   ").startsWith("Hello, stranger!"))
    }

    @Test
    fun counterIncrements() {
        val c = Counter()
        c.increment(); c.increment()
        assertEquals(2, c.value)
    }
}
