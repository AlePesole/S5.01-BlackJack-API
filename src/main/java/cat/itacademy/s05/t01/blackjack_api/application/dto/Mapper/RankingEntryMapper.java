package cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper;

import cat.itacademy.s05.t01.blackjack_api.application.dto.RankingEntry;
import cat.itacademy.s05.t01.blackjack_api.domain.model.PlayerStats;
import cat.itacademy.s05.t01.blackjack_api.domain.port.RankingRepository;

public class RankingEntryMapper {
    public static RankingEntry toRankingEntry(PlayerStats stats) {
        return new RankingEntry(
                stats.playerId(),
                stats.wins(),
                stats.losses(),
                stats.pushes(),
                stats.totalGames(),
                stats.winRate()
        );
    }
}
