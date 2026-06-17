package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mysql.repository;

import cat.itacademy.s05.t01.blackjack_api.domain.event.GameFinishedEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;
import cat.itacademy.s05.t01.blackjack_api.domain.model.PlayerStats;
import cat.itacademy.s05.t01.blackjack_api.domain.port.RankingRepository;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mysql.entity.PlayerStatsEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MySqlRankingRepositoryAdapter implements RankingRepository {

    private final JpaPlayerStatsRepository jpaRepository;

    public MySqlRankingRepositoryAdapter(JpaPlayerStatsRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void recordFinishedGame(GameFinishedEvent event) {
        PlayerStatsEntity stats = jpaRepository.findById(event.playerId())
                .orElseGet(() -> new PlayerStatsEntity(event.playerId()));

        if (event.result() == GameStatus.PLAYER_WIN) {
            stats.recordWin();
        } else if (event.result() == GameStatus.DEALER_WIN) {
            stats.recordLoss();
        } else {
            stats.recordPush();
        }

        jpaRepository.save(stats);
    }

    @Override
    public List<PlayerStats> findRanking() {
        return jpaRepository.findAllOrderedByRanking().stream()
                .map(e -> new PlayerStats(
                        e.getPlayerId(),
                        e.getWins(),
                        e.getLosses(),
                        e.getPushes(),
                        e.getTotalGames()
                ))
                .toList();
    }
}
