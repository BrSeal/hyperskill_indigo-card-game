import deck.Deck
import deck.Rank
import deck.Suit

fun main(){
    val deck = Deck()

    println(Rank.entries.joinToString(" "){ it.sign})
    println(Suit.entries.joinToString(" "){ it.sign})
    println(deck.cards.joinToString(" "))
}