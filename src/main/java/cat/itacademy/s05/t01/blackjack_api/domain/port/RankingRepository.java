package cat.itacademy.s05.t01.blackjack_api.domain.port;

import cat.itacademy.s05.t01.blackjack_api.domain.event.GameFinishedEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.model.PlayerStats;

import java.util.List;

public interface RankingRepository {
    void recordFinishedGame(GameFinishedEvent event);
    List<PlayerStats> findRanking();
}
