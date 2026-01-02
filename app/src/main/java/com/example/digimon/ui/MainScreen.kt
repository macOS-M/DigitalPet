package com.example.digimon.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.digimon.viewmodel.MonsterViewModel

@Composable
fun MainScreen(viewModel: MonsterViewModel = viewModel()) {
    val monster = viewModel.monster.value

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(monster.name, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("Hunger: ${monster.hunger}")
        Text("Happiness: ${monster.happiness}")
        Spacer(Modifier.height(16.dp))
        Button(onClick = { viewModel.feed() }) { Text("Feed") }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { viewModel.play() }) { Text("Play") }
    }
}
