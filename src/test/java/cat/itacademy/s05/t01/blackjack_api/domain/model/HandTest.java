package cat.itacademy.s05.t01.blackjack_api.domain.model;

import org.junit.jupiter.api.Test;

import static cat.itacademy.s05.t01.blackjack_api.domain.model.Rank.*;
import static cat.itacademy.s05.t01.blackjack_api.domain.model.Suit.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class HandTest {

    @Test
    void valueWithNoAce() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, TEN));
        hand.addCard(new Card(HEARTS, EIGHT));
        assertThat(hand.value()).isEqualTo(18);
    }

    @Test
    void aceCountsAs11WhenPossible() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, ACE));
        hand.addCard(new Card(HEARTS, SEVEN));
        assertThat(hand.value()).isEqualTo(18);
    }

    @Test
    void aceCountsAs1WhenNecessary() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, ACE));
        hand.addCard(new Card(HEARTS, TEN));
        hand.addCard(new Card(HEARTS, FIVE));
        assertThat(hand.value()).isEqualTo(16);
    }

    @Test
    void twoAces() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, ACE));
        hand.addCard(new Card(HEARTS, ACE));
        assertThat(hand.value()).isEqualTo(12);
    }

    @Test
    void bustDetection() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, TEN));
        hand.addCard(new Card(HEARTS, TEN));
        hand.addCard(new Card(HEARTS, TWO));
        assertThat(hand.isBust()).isTrue();
    }

    @Test
    void blackjackDetection() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, ACE));
        hand.addCard(new Card(HEARTS, KING));
        assertThat(hand.isBlackjack()).isTrue();
    }

    @Test
    void notBlackjackWithThreeCardsAndValue21() {
        Hand hand = new Hand();
        hand.addCard(new Card(HEARTS, SEVEN));
        hand.addCard(new Card(HEARTS, SEVEN));
        hand.addCard(new Card(HEARTS, SEVEN));
        assertThat(hand.isBlackjack()).isFalse();
        assertThat(hand.value()).isEqualTo(21);
    }
}