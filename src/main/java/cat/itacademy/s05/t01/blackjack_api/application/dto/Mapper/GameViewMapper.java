package cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.DealerHandView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.HandView;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Game;

import static cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper.DealerViewMapper.toDealerHandView;
import static cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper.HandViewMapper.toHandView;

public class GameViewMapper {
    public static GameView toView(Game game) {
        HandView playerView = toHandView(game.getPlayerHand());
        DealerHandView dealerView = toDealerHandView(game.getDealerHand(), game.isInProgress());

        return new GameView(
                game.getId(),
                game.getPlayerId(),
                game.getStatus(),
                playerView,
                dealerView,
                game.getCreatedAt(),
                game.getFinishedAt()
        );
    }
}