package cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.CardView;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Card;

public final class CardViewMapper {
    public static CardView from(Card card) {
        return new CardView(card.suit().name(), card.rank().name(), card.value());
    }

    public static CardView hidden() {
        return new CardView("HIDDEN", "HIDDEN", 0);
    }
}
