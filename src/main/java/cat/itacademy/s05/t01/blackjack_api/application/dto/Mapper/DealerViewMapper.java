package cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.CardView;
import cat.itacademy.s05.t01.blackjack_api.application.dto.DealerHandView;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Card;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Hand;

import java.util.ArrayList;
import java.util.List;

public class DealerViewMapper {
    public static DealerHandView toDealerHandView(Hand hand, boolean inProgress) {
        if (!inProgress) {
            List<CardView> allCards = hand.getCards().stream()
                    .map(CardViewMapper::from)
                    .toList();
            return new DealerHandView(allCards, true, hand.value());
        }

        List<CardView> visible = new ArrayList<>();
        List<Card> cards = hand.getCards();
        for (int i = 0; i < cards.size(); i++) {
            visible.add(i == 0 ? CardViewMapper.from(cards.get(i)) : CardViewMapper.hidden());
        }
        return new DealerHandView(visible, false, null);
    }
}
