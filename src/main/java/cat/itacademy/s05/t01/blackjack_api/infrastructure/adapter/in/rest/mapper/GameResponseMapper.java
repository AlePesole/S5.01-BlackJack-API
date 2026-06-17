package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.GameResponse;

public class GameResponseMapper {
    public static GameResponse from(GameView view) {
        return new GameResponse(
                view.gameId(),
                view.playerId(),
                view.status(),
                HandResponseMapper.from(view.playerHand()),
                DealerHandResponseMapper.from(view.dealerHand()),
                view.createdAt(),
                view.finishedAt()
        );
    }
}
