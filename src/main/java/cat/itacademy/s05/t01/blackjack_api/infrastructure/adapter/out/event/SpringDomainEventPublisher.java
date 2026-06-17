package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.event;

import cat.itacademy.s05.t01.blackjack_api.domain.event.DomainEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.port.DomainEventPublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class SpringDomainEventPublisher implements DomainEventPublisher {

    private final ApplicationEventPublisher springPublisher;

    public SpringDomainEventPublisher(ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        springPublisher.publishEvent(event);
    }
}