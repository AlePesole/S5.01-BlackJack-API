package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.DealerHandView;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.CardResponse;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.DealerHandResponse;

public class DealerHandResponseMapper {
    public static DealerHandResponse from(DealerHandView dealer) {
        return new DealerHandResponse(
                dealer.visibleCards().stream().map(CardResponseMapper::from).toList(),
                dealer.fullyRevealed(),
                dealer.knownValue()
        );
    }
}
