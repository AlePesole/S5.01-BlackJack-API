package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.CardView;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.CardResponse;

public class CardResponseMapper {
    public static CardResponse from(CardView card) {
        return new CardResponse(card.suit(), card.rank(), card.value());
    }
}
