package cat.itacademy.s05.t01.blackjack_api.domain.event;

import ch.qos.logback.core.status.InfoStatus;

import java.time.Instant;

public interface DomainEvent {
    String gameId();
    Instant occurredAt();
}
