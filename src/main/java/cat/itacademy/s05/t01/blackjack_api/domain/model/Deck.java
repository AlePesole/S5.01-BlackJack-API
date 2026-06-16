package cat.itacademy.s05.t01.blackjack_api.domain.model;

import cat.itacademy.s05.t01.blackjack_api.domain.Exception.EmptyDeckException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cards;

    private Deck(List<Card> cards) {
        this.cards = new ArrayList<>(cards);
    }

    public static Deck standard() {
        List<Card> cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
        return new Deck(cards);
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card deal() {
        if(cards.isEmpty()) throw new EmptyDeckException("Cannot deal from an empty deck");
        return cards.removeFirst();
    }

    public List<Card> getCards() {
        return Collections.unmodifiableList(cards);
    }

    public int size() {
        return cards.size();
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public static Deck of(List<Card> cards) { //for test
        return new Deck(cards);
    }
}
