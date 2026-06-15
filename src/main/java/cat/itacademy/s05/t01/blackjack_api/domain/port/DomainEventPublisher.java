package cat.itacademy.s05.t01.blackjack_api.domain.port;

import cat.itacademy.s05.t01.blackjack_api.domain.event.DomainEvent;

public interface DomainEventPublisher {
    void publish(DomainEvent event);
}
