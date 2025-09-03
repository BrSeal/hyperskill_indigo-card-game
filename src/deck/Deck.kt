package deck

const val DEFAULT_DECK_SIZE = 52

class Deck {
    val cards: MutableList<Card> = MutableList(DEFAULT_DECK_SIZE) {
        val rank = Rank.entries[it % Rank.entries.size]
        val suit = Suit.entries[it % Suit.entries.size]
        Card(rank, suit)
    }

    fun shuffle() {
        cards.shuffle()
    }

    fun get(n: Int): List<Card> {
        require(n <= cards.size) {"The remaining cards are insufficient to meet the request."}
        val lastCards = cards.takeLast(n)
        repeat(n) { cards.removeLast() }
        return lastCards
    }
}