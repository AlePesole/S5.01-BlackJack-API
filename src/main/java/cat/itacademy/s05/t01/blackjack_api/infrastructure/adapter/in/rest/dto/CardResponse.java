package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

import cat.itacademy.s05.t01.blackjack_api.application.dto.CardView;

public record CardResponse(
        String suit,
        String rank,
        int value) {
}