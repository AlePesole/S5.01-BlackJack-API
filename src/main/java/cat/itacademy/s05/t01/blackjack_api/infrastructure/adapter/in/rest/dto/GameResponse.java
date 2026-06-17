package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "Full game state as seen by the player")
public record GameResponse(
        @Schema(description = "Unique game ID") String gameId,
        @Schema(description = "Player identifier") String playerId,
        @Schema(description = "Current game status") GameStatus status,
        HandResponse playerHand,
        DealerHandResponse dealerHand,
        Instant createdAt,
        Instant finishedAt
) {}
