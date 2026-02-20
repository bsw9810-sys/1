package com.example.spidersolitaire

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    SpiderGameApp()
                }
            }
        }
    }
}

@Composable
private fun SpiderGameApp() {
    val engine = remember { SpiderGameEngine() }
    var gameState by remember { mutableStateOf(engine.newGame()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B6E4F))
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Пасьянс Паук (1 масть)",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Собрано: ${gameState.completedSequences}",
                color = Color.White
            )
        }

        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Раздач из колоды: ${gameState.stockDealsLeft}",
                color = Color.White
            )
            Button(onClick = { gameState = engine.newGame() }) {
                Text("Новая игра")
            }
        }

        Spacer(Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(gameState.tableau) { index, column ->
                TableauColumn(index = index + 1, cards = column)
            }
        }
    }
}

@Composable
private fun TableauColumn(index: Int, cards: List<Card>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text("Колонка $index", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                cards.takeLast(7).forEach { card ->
                    CardFace(card = card)
                }
            }
        }
    }
}

@Composable
private fun CardFace(card: Card) {
    val label = if (card.faceUp) card.shortName() + "♠" else "🂠"
    Surface(
        modifier = Modifier
            .width(44.dp)
            .height(60.dp)
            .border(1.dp, Color.Black),
        color = if (card.faceUp) Color.White else Color(0xFF1E3A8A)
    ) {
        Column(modifier = Modifier.padding(6.dp)) {
            Text(text = label)
        }
    }
}
