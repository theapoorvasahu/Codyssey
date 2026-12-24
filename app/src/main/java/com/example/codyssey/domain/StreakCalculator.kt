package com.example.codyssey.domain

fun nextStreak(lastActiveDay: Long?, today: Long, currentStreak: Int): Int{
    return when (lastActiveDay) {
        today -> currentStreak
        today - 1 -> currentStreak + 1
        else -> 1
    }
}