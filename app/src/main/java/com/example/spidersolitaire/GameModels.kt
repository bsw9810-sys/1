package com.example.spidersolitaire

enum class Suit {
    SPADES
}

enum class Rank(val value: Int) {
    KING(13),
    QUEEN(12),
    JACK(11),
    TEN(10),
    NINE(9),
    EIGHT(8),
    SEVEN(7),
    SIX(6),
    FIVE(5),
    FOUR(4),
    THREE(3),
    TWO(2),
    ACE(1)
}

data class Card(
    val suit: Suit,
    val rank: Rank,
    val faceUp: Boolean = false
) {
    fun withFaceUp(faceUp: Boolean): Card = copy(faceUp = faceUp)

    fun shortName(): String = when (rank) {
        Rank.ACE -> "A"
        Rank.KING -> "K"
        Rank.QUEEN -> "Q"
        Rank.JACK -> "J"
        Rank.TEN -> "10"
        Rank.NINE -> "9"
        Rank.EIGHT -> "8"
        Rank.SEVEN -> "7"
        Rank.SIX -> "6"
        Rank.FIVE -> "5"
        Rank.FOUR -> "4"
        Rank.THREE -> "3"
        Rank.TWO -> "2"
    }
}

data class SpiderState(
    val tableau: List<List<Card>>,
    val stockDealsLeft: Int,
    val completedSequences: Int
)
