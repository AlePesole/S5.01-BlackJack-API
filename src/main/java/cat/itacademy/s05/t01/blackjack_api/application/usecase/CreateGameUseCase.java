package cat.itacademy.s05.t01.blackjack_api.application.usecase;

import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper.GameViewMapper;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Deck;
import cat.itacademy.s05.t01.blackjack_api.domain.model.DeckShuffler;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Game;
import cat.itacademy.s05.t01.blackjack_api.domain.port.DomainEventPublisher;
import cat.itacademy.s05.t01.blackjack_api.domain.port.GameRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateGameUseCase {
    private final GameRepository gameRepository;
    private final DomainEventPublisher eventPublisher;
    private final DeckShuffler deckShuffler;

    CreateGameUseCase(GameRepository gameRepository, DomainEventPublisher eventPublisher,  DeckShuffler deckShuffler) {
        this.gameRepository = gameRepository;
        this.eventPublisher = eventPublisher;
        this.deckShuffler = deckShuffler;

    }

    public GameView execute(String playerId) {
        Game game = Game.start(playerId, Deck.standard(), deckShuffler);
        gameRepository.save(game);
        game.pullDomainEvents().forEach(eventPublisher::publish);
        return GameViewMapper.toView(game);
    }
}
