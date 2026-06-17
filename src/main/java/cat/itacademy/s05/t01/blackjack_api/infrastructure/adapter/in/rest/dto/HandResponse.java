package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

import java.util.List;

public record HandResponse(
        List<CardResponse> cards,
        int value
) {}
