package cat.itacademy.s05.t01.blackjack_api.domain.event;

import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;

import java.time.Instant;

public record GameFinishedEvent(
        String gameId,
        String playerId,
        GameStatus result,
        int playerFinalValue,
        int dealerFinalValue,
        Instant occurredAt
) implements DomainEvent {}
