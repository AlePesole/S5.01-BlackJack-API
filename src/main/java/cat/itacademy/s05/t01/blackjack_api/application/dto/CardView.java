package cat.itacademy.s05.t01.blackjack_api.application.dto;

import cat.itacademy.s05.t01.blackjack_api.domain.model.Card;

public record CardView(
        String suit,
        String rank,
        int value
) {}
