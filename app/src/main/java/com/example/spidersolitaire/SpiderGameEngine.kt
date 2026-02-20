package com.example.spidersolitaire

import kotlin.random.Random

class SpiderGameEngine(
    seed: Int = Random.nextInt()
) {
    private val random = Random(seed)

    fun newGame(): SpiderState {
        val deck = buildDeck().shuffled(random).toMutableList()
        val tableau = MutableList(10) { mutableListOf<Card>() }

        repeat(10) { column ->
            val cardsInColumn = if (column < 4) 6 else 5
            repeat(cardsInColumn) { row ->
                val card = deck.removeLast()
                val isLastInColumn = row == cardsInColumn - 1
                tableau[column] += card.withFaceUp(isLastInColumn)
            }
        }

        return SpiderState(
            tableau = tableau.map { it.toList() },
            stockDealsLeft = 5,
            completedSequences = 0
        )
    }

    private fun buildDeck(): List<Card> {
        val oneSuit = Rank.entries.map { rank -> Card(suit = Suit.SPADES, rank = rank) }
        return List(8) { oneSuit }.flatten()
    }
}
