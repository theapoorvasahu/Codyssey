package com.example.codyssey

import com.example.codyssey.domain.nextStreak
import org.junit.Assert.assertEquals
import org.junit.Test

class StreakCalculatorTest {
    @Test
    fun sameDay() {
        val result = nextStreak(lastActiveDay = 100, today = 100, currentStreak = 3)
        assertEquals(3, result)
    }

    @Test
    fun yesterday() {
        val result = nextStreak(lastActiveDay = 99, today = 100, currentStreak = 3)
        assertEquals(4, result)
    }

    @Test
    fun gap() {
        val result = nextStreak(lastActiveDay = 97, today = 100, currentStreak = 3)
        assertEquals(1, result)
    }

    @Test
    fun neverActive() {
        val result = nextStreak(lastActiveDay = null, today = 100, currentStreak = 0)
        assertEquals(1, result)
    }
}