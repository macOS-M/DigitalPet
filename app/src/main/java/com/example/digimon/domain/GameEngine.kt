package com.example.digimon.domain

object GameEngine {

    fun feed(monster: Monster): Monster{
        return monster.copy(
            hunger = (monster.hunger + 10).coerceAtMost(100),
            lastUpdated = System.currentTimeMillis()
        )
    }

    fun play(monster: Monster): Monster {
        return monster.copy(
            happiness = (monster.happiness + 10).coerceAtMost(100),
            lastUpdated = System.currentTimeMillis()
        )
    }

    fun decay(monster: Monster, now:Long): Monster{
        val elapsedMinutes = (now - monster.lastUpdated) / 60000

        if (elapsedMinutes <=0) return monster

        return monster.copy(
            hunger = (monster.hunger - elapsedMinutes.toInt()).coerceAtLeast(0),
            happiness = (monster.happiness - elapsedMinutes.toInt()).coerceAtLeast(0),
            lastUpdated = now
        )
    }
}