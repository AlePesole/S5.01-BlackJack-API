package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.RankingEntry;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.RankingEntryResponse;

public class RankingEntryResponseMapper {
    public static RankingEntryResponse from(RankingEntry entry) {
        return new RankingEntryResponse(
                entry.playerId(), entry.wins(), entry.losses(),
                entry.pushes(), entry.totalGames(), entry.winRate()
        );
    }
}
