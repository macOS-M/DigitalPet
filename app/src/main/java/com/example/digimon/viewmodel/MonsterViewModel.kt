package com.example.digimon.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.digimon.domain.EvolutionStage
import com.example.digimon.domain.GameEngine
import com.example.digimon.domain.Monster

class MonsterViewModel : ViewModel() {

    var monster = mutableStateOf(
        Monster(
            name = "Botamon",
            stage = EvolutionStage.BABY,
            hunger = 50,
            happiness = 50,
            lastUpdated = System.currentTimeMillis()
        )
    )
        private set

    fun feed(){
        monster.value = GameEngine.feed(monster.value)
    }

    fun play(){
        monster.value = GameEngine.play(monster.value)
    }
    fun refresh(){
        monster.value = GameEngine.decay(
            monster.value,
            System.currentTimeMillis()
        )
    }
}