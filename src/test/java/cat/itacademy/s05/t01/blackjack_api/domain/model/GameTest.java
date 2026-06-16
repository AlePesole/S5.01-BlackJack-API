package cat.itacademy.s05.t01.blackjack_api.domain.model;

import cat.itacademy.s05.t01.blackjack_api.domain.Exception.GameAlreadyFinishedException;
import cat.itacademy.s05.t01.blackjack_api.domain.event.GameFinishedEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.event.GameStartedEvent;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static cat.itacademy.s05.t01.blackjack_api.domain.model.Rank.*;
import static cat.itacademy.s05.t01.blackjack_api.domain.model.Suit.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {


    private Game startWith(Card... cardsInDealOrder) {
        List<Card> ordered = new ArrayList<>(List.of(cardsInDealOrder));
        // Fill deck
        for (int i = ordered.size(); i < 52; i++) {
            ordered.add(new Card(CLUBS, TWO));
        }
        Deck deck = Deck.of(ordered);
        return Game.start("player-1", deck, DeckShuffler.noOp());
    }

    @Test
    void gameStartsWithTwoCardsEach() {
        Game game = startWith(
                new Card(HEARTS, TEN),   // player card 1
                new Card(SPADES, FIVE),  // dealer card 1
                new Card(HEARTS, EIGHT), // player card 2
                new Card(SPADES, SIX)    // dealer card 2
        );

        assertThat(game.getPlayerHand().size()).isEqualTo(2);
        assertThat(game.getDealerHand().size()).isEqualTo(2);
        assertThat(game.getStatus()).isEqualTo(GameStatus.IN_PROGRESS);
    }

    @Test
    void gameStartEmitsGameStartedEvent() {
        Game game = startWith(
                new Card(HEARTS, TEN), new Card(SPADES, FIVE),
                new Card(HEARTS, EIGHT), new Card(SPADES, SIX)
        );

        assertThat(game.pullDomainEvents()).hasAtLeastOneElementOfType(GameStartedEvent.class);
    }

    @Test
    void playerBlackjackResolvesImmediately() {
        // Player: Ace + King = 21 (BJ); Dealer: 5 + 6 = 11
        Game game = startWith(
                new Card(HEARTS, ACE),
                new Card(SPADES, FIVE),
                new Card(HEARTS, KING),
                new Card(SPADES, SIX)
        );

        assertThat(game.getStatus()).isEqualTo(GameStatus.PLAYER_WIN);
    }

    @Test
    void dealerBlackjackResolvesImmediately() {
        // Player: 5 + 6 = 11; Dealer: Ace + King = BJ
        Game game = startWith(
                new Card(HEARTS, FIVE),
                new Card(SPADES, ACE),
                new Card(HEARTS, SIX),
                new Card(SPADES, KING)
        );

        assertThat(game.getStatus()).isEqualTo(GameStatus.DEALER_WIN);
    }

    @Test
    void bothBlackjackIsPush() {
        Game game = startWith(
                new Card(HEARTS, ACE),
                new Card(SPADES, ACE),
                new Card(HEARTS, KING),
                new Card(SPADES, KING)
        );

        assertThat(game.getStatus()).isEqualTo(GameStatus.PUSH);
    }

    @Test
    void hitAddsCardToPlayerHand() {
        Game game = startWith(
                new Card(HEARTS, FOUR),    // player 1
                new Card(SPADES, FIVE),    // dealer 1
                new Card(HEARTS, THREE),   // player 2 = total 7
                new Card(SPADES, SIX),     // dealer 2
                new Card(DIAMONDS, TWO)    // next hit card
        );
        game.pullDomainEvents();

        game.hit();

        assertThat(game.getPlayerHand().size()).isEqualTo(3);
        assertThat(game.getPlayerHand().value()).isEqualTo(9);
        assertThat(game.getStatus()).isEqualTo(GameStatus.IN_PROGRESS);
    }

    @Test
    void playerBustEndsGameWithDealerWin() {
        Game game = startWith(
                new Card(HEARTS, TEN),   // player 1
                new Card(SPADES, FIVE),  // dealer 1
                new Card(HEARTS, NINE),  // player 2 = 19
                new Card(SPADES, SIX),   // dealer 2
                new Card(CLUBS, FIVE)    // hit = 24 BUST
        );
        game.pullDomainEvents();

        game.hit();

        assertThat(game.getStatus()).isEqualTo(GameStatus.DEALER_WIN);
        assertThat(game.getPlayerHand().isBust()).isTrue();
    }

    @Test
    void bustEmitsGameFinishedEvent() {
        Game game = startWith(
                new Card(HEARTS, TEN), new Card(SPADES, FIVE),
                new Card(HEARTS, NINE), new Card(SPADES, SIX),
                new Card(CLUBS, FIVE)
        );
        game.pullDomainEvents();

        game.hit();

        assertThat(game.pullDomainEvents()).hasAtLeastOneElementOfType(GameFinishedEvent.class);
    }

    @Test
    void standTriggersDealerDraw() {
        // Player: 10 + 9 = 19; Dealer: 5 + 6 = 11 = draws until >= 17
        Game game = startWith(
                new Card(HEARTS, TEN),    // player 1
                new Card(SPADES, FIVE),   // dealer 1
                new Card(HEARTS, NINE),   // player 2 = 19
                new Card(SPADES, SIX),    // dealer 2 = 11
                new Card(CLUBS, SEVEN)    // dealer draw = 18
        );
        game.pullDomainEvents();

        game.stand();

        assertThat(game.getDealerHand().size()).isEqualTo(3);
        assertThat(game.getDealerHand().value()).isEqualTo(18);
        assertThat(game.getStatus()).isEqualTo(GameStatus.PLAYER_WIN); // 19 > 18
    }

    @Test
    void dealerBustMeansPlayerWin() {
        // Dealer: 9 + 6 = 15 = draws King = 25 BUST
        Game game = startWith(
                new Card(HEARTS, TEN),   // player 1
                new Card(SPADES, NINE),  // dealer 1
                new Card(HEARTS, NINE),  // player 2 = 19
                new Card(SPADES, SIX),   // dealer 2 = 15
                new Card(CLUBS, KING)    // dealer draw = 25 BUST
        );
        game.pullDomainEvents();

        game.stand();

        assertThat(game.getDealerHand().isBust()).isTrue();
        assertThat(game.getStatus()).isEqualTo(GameStatus.PLAYER_WIN);
    }

    @Test
    void equalValueIsPush() {
        // Player: 10 + 9 = 19; Dealer: 9 + 10 = 19
        Game game = startWith(
                new Card(HEARTS, TEN),   // player 1
                new Card(SPADES, NINE),  // dealer 1
                new Card(HEARTS, NINE),  // player 2 = 19
                new Card(SPADES, TEN)    // dealer 2 = 19 (>= 17, no draw needed)
        );
        game.pullDomainEvents();

        game.stand();

        assertThat(game.getStatus()).isEqualTo(GameStatus.PUSH);
    }

    @Test
    void dealerWinsWhenDealerValueHigher() {
        // Player: 10 + 7 = 17; Dealer: 9 + 10 = 19
        Game game = startWith(
                new Card(HEARTS, TEN),   // player 1
                new Card(SPADES, NINE),  // dealer 1
                new Card(HEARTS, SEVEN), // player 2 = 17
                new Card(SPADES, TEN)    // dealer 2 = 19
        );
        game.pullDomainEvents();

        game.stand();

        assertThat(game.getStatus()).isEqualTo(GameStatus.DEALER_WIN);
    }

    @Test
    void hitOnFinishedGameThrows() {
        Game game = startWith(
                new Card(HEARTS, ACE),
                new Card(SPADES, FIVE),
                new Card(HEARTS, KING),
                new Card(SPADES, SIX)
        );

        assertThatThrownBy(game::hit)
                .isInstanceOf(GameAlreadyFinishedException.class);
    }

    @Test
    void standOnFinishedGameThrows() {
        Game game = startWith(
                new Card(HEARTS, ACE),
                new Card(SPADES, FIVE),
                new Card(HEARTS, KING),
                new Card(SPADES, SIX)
        );

        assertThatThrownBy(game::stand)
                .isInstanceOf(GameAlreadyFinishedException.class);
    }
}