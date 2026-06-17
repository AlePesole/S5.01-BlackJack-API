package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

import cat.itacademy.s05.t01.blackjack_api.application.dto.DealerHandView;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "Dealer hand — second card hidden while game is in progress")
public record DealerHandResponse(
        List<CardResponse> visibleCards,
        boolean fullyRevealed,
        Integer knownValue
) {}
