package cat.itacademy.s05.t01.blackjack_api.application.usecase;

import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper.GameViewMapper;
import cat.itacademy.s05.t01.blackjack_api.domain.Exception.GameNotFoundException;
import cat.itacademy.s05.t01.blackjack_api.domain.port.DomainEventPublisher;
import cat.itacademy.s05.t01.blackjack_api.domain.port.GameRepository;
import org.springframework.stereotype.Service;

@Service
public class StandUseCase {
    private final GameRepository gameRepository;
    private final DomainEventPublisher eventPublisher;

    public StandUseCase(GameRepository gameRepository, DomainEventPublisher eventPublisher) {
        this.gameRepository = gameRepository;
        this.eventPublisher = eventPublisher;
    }

    public GameView execute(String gameId) {
        var game = gameRepository.findById(gameId)
                .orElseThrow(() -> new GameNotFoundException(gameId));

        game.stand();
        gameRepository.save(game);
        game.pullDomainEvents().forEach(eventPublisher::publish);
        return GameViewMapper.toView(game);
    }
}
