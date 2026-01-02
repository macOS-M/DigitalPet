package com.example.digimon.domain

enum class EvolutionStage {
    BABY,
    ROOKIE,
    CHAMPION
}

data class Monster(
    val id: Int = 0,
    val name: String,
    val stage: EvolutionStage,
    val hunger: Int,
    val happiness: Int,
    val lastUpdated: Long
)
