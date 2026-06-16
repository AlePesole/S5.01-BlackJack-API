package cat.itacademy.s05.t01.blackjack_api.domain.model;

import cat.itacademy.s05.t01.blackjack_api.domain.Exception.GameAlreadyFinishedException;
import cat.itacademy.s05.t01.blackjack_api.domain.event.DomainEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.event.GameFinishedEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.event.GameStartedEvent;
import lombok.Getter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
public class Game {

    private final String id;
    private final String playerId;
    private final Deck deck;
    private final Hand playerHand;
    private final Hand dealerHand;
    private GameStatus status;
    private final Instant createdAt;
    private Instant finishedAt;

    private final List<DomainEvent> domainEvents = new ArrayList<>();

    private Game(String id, String playerId, Deck deck, Hand playerHand, Hand dealerHand,
                 GameStatus status, Instant createdAt, Instant finishedAt) {
        this.id = id;
        this.playerId = playerId;
        this.deck = deck;
        this.playerHand = playerHand;
        this.dealerHand = dealerHand;
        this.status = status;
        this.createdAt = createdAt;
        this.finishedAt = finishedAt;
    }

    public static Game start(String playerId, Deck deck, DeckShuffler shuffler) {
        shuffler.shuffle(deck);

        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());
        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());

        String gameId = UUID.randomUUID().toString();
        Instant now = Instant.now();

        Game game = new Game(gameId, playerId, deck, playerHand, dealerHand,
                GameStatus.IN_PROGRESS, now, null);

        game.domainEvents.add(new GameStartedEvent(gameId, playerId, now));
        game.resolveBlackjack();
        return game;
    }

    public static Game reconstitute(String id, String playerId, Deck deck, Hand playerHand,
                                    Hand dealerHand, GameStatus status, Instant createdAt,
                                    Instant finishedAt) {
        return new Game(id, playerId, deck, playerHand, dealerHand, status, createdAt, finishedAt);
    }

    public void hit() {
        requireInProgress();
        playerHand.addCard(deck.deal());

        if (playerHand.isBust()) {
            finishGame(GameStatus.DEALER_WIN);
        }
    }

    public void stand() {
        requireInProgress();

        while (dealerHand.value() < 17) {
            dealerHand.addCard(deck.deal());
        }

        GameStatus result = resolveResult();
        finishGame(result);
    }

    private void resolveBlackjack() {
        boolean playerBJ = playerHand.isBlackjack();
        boolean dealerBJ = dealerHand.isBlackjack();

        if (playerBJ && dealerBJ) {
            finishGame(GameStatus.PUSH);
        } else if (playerBJ) {
            finishGame(GameStatus.PLAYER_WIN);
        } else if (dealerBJ) {
            finishGame(GameStatus.DEALER_WIN);
        }
    }

    private GameStatus resolveResult() {
        int playerValue = playerHand.value();
        int dealerValue = dealerHand.value();

        if (dealerHand.isBust()) return GameStatus.PLAYER_WIN;
        if (playerValue > dealerValue) return GameStatus.PLAYER_WIN;
        if (dealerValue > playerValue) return GameStatus.DEALER_WIN;
        return GameStatus.PUSH;
    }

    private void finishGame(GameStatus result) {
        this.status = result;
        this.finishedAt = Instant.now();
        domainEvents.add(new GameFinishedEvent(id, playerId, result,
                playerHand.value(), dealerHand.value(), finishedAt));
    }

    private void requireInProgress() {
        if (status != GameStatus.IN_PROGRESS) {
            throw new GameAlreadyFinishedException("Game " + id + " is already finished with status " + status);
        }
    }

    public List<DomainEvent> pullDomainEvents() {
        List<DomainEvent> events = new ArrayList<>(domainEvents);
        domainEvents.clear();
        return events;
    }

    public boolean isInProgress() { return status == GameStatus.IN_PROGRESS;}
}
