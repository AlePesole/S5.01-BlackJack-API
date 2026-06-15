package cat.itacademy.s05.t01.blackjack_api.application.dto;

import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;

import java.time.Instant;

public record GameView(
        String gameId,
        String playerId,
        GameStatus status,
        HandView playerHand,
        DealerHandView dealerHand,
        Instant createdAt,
        Instant finishedAt
) {}
