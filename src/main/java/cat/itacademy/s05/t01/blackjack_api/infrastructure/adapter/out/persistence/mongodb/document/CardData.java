package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document;

import cat.itacademy.s05.t01.blackjack_api.domain.model.Card;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Rank;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Suit;

public record CardData(
        Suit suit,
        Rank rank
) {}
