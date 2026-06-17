package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.mapper;

import cat.itacademy.s05.t01.blackjack_api.domain.model.Card;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.CardData;

public class CardDataMapper {
    public static CardData from(Card card) {
        return new CardData(card.suit(), card.rank());
    }

    public static Card toDomain(CardData cardData) {
        return new Card(cardData.suit(), cardData.rank());
    }
}
