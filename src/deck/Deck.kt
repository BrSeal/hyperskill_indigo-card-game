package deck

const val DEFAULT_DECK_SIZE = 52

class Deck() {
    val cards: Array<Card>

    init {
        cards = Array(DEFAULT_DECK_SIZE) {
            val rank = Rank.entries[it % Rank.entries.size]
            val suit = Suit.entries[it % Suit.entries.size]
            Card(rank, suit)
        }
    }
}