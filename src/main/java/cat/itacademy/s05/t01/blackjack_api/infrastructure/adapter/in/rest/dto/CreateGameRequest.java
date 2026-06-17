package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateGameRequest(
        @Schema(description = "Player identifier", example = "player-1")
        String playerId
) {}
