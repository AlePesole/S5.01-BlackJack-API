package cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.CardView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.HandView;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Hand;

import java.util.List;

public class HandViewMapper {
    public static HandView toHandView(Hand hand) {
        List<CardView> cards = hand.getCards().stream()
                .map(CardViewMapper::from)
                .toList();
        return new HandView(cards, hand.value());
    }
}
