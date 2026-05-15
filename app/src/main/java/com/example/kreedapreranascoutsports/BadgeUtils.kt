package com.example.kreedapreranascoutsports

object BadgeUtils {

    fun getBadge(score: Int): String {

        return when {
            score >= 90 -> "🥇 Gold"
            score >= 80 -> "🥈 Silver"
            score >= 70 -> "🥉 Bronze"
            else -> "⭐ Beginner"
        }
    }
}