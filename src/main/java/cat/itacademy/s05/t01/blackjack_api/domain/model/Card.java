package cat.itacademy.s05.t01.blackjack_api.domain.model;

public record Card(Suit suit, Rank rank) {

    public int value() {
        return rank.getValue();
    }

    public boolean isAce() { return rank == Rank.ACE; }
}
