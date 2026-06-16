package cat.itacademy.s05.t01.blackjack_api.infrastructure.config;

import cat.itacademy.s05.t01.blackjack_api.domain.model.DeckShuffler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public DeckShuffler deckShuffler() {
        return DeckShuffler.random();
    }
}