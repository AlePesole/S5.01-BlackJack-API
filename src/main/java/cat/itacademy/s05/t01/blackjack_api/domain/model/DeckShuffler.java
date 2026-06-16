package cat.itacademy.s05.t01.blackjack_api.domain.model;

@FunctionalInterface
public interface DeckShuffler {
    void shuffle(Deck deck);

    static DeckShuffler noOp() {
        return deck -> {};
    }


    static DeckShuffler random() {
        return Deck::shuffle;
    }
}
