package cat.itacademy.s05.t01.blackjack_api.domain.port;

import cat.itacademy.s05.t01.blackjack_api.domain.model.Game;

import java.util.Optional;

public interface GameRepository {
    Game save(Game game);
    Optional<Game> findById(String id);
}
