package cat.itacademy.s05.t01.blackjack_api.application.dto;

import java.util.List;

public record DealerHandView(
        List<CardView> visibleCards,
        boolean fullyRevealed,
        Integer knownValue
) {}
