package cat.itacademy.s05.t01.blackjack_api.domain.event;

import java.time.Instant;

public record GameStartedEvent(
        String gameId,
        String playerId,
        Instant occurredAt
) implements DomainEvent {}