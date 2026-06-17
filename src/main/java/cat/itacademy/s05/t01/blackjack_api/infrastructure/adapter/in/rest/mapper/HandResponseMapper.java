package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.HandView;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.CardResponse;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.HandResponse;

public class HandResponseMapper {
    public static HandResponse from(HandView hand) {
        return new HandResponse(
                hand.cards().stream().map(CardResponseMapper::from).toList(),
                hand.value()
        );
    }
}
