import deck.Card
import deck.Deck
import deck.Rank
import deck.Suit
import java.lang.NumberFormatException

var deck = Deck()

fun main() {
//    stage1()
    stage2()


}

fun stage1() {
    println(Rank.entries.joinToString(" ") { it.sign })
    println(Suit.entries.joinToString(" ") { it.sign })
    printlnCards(deck.cards)
}

fun stage2() {
    while (true) {
        println("Choose an action (reset, shuffle, get, exit):")
        val action = readln()
        when (action) {
            "reset" -> reset()
            "shuffle" -> shuffle()
            "get" -> getCards()
            "exit" -> break
            else -> println("Wrong action.")
        }
    }
    println("Bye")
}

fun reset() {
    println("Card deck is reset.")
    deck = Deck()
}

fun shuffle() {
    println("Card deck is shuffled.")
    deck.shuffle()
}

fun getCards() {
    println("Number of cards:")
    try {
        val n = readln().toInt()
        require(n in 1..52) { "Invalid number of cards." }
        val cards = deck.get(n)
        printlnCards(cards)
    } catch (e: NumberFormatException) {
        println("Invalid number of cards.")
    } catch (e: Exception) {
        println(e.message)
    }
}

fun printlnCards(cards: List<Card>) = println(cards.joinToString(" "))


var count = 0
fun readln(): String {
    val result = when (++count) {
        1 -> "reset"
        2 -> "shuffle"
        3 -> "get"
        4 -> "10"
        5 -> "get"
        6 -> "6"
        7 -> "reset"
        8 -> "get"
        9 -> "52"
        10 -> "reset"
        11 -> "shuffle"
        12 -> "get"
        13 -> "52"
        else -> "exit"
    }
    println(result)
    return result
}