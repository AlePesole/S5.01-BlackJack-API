package cat.itacademy.s05.t01.blackjack_api.application.usecase;

import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper.GameViewMapper;
import cat.itacademy.s05.t01.blackjack_api.domain.Exception.GameNotFoundException;
import cat.itacademy.s05.t01.blackjack_api.domain.port.GameRepository;
import org.springframework.stereotype.Service;

@Service
public class GetGameUserCase {
    private final GameRepository gameRepository;

    public GetGameUserCase(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public GameView execute(String gameId) {
        return gameRepository.findById(gameId)
                .map(GameViewMapper::toView)
                .orElseThrow(() -> new GameNotFoundException("Game not found" + gameId));
    }
}
