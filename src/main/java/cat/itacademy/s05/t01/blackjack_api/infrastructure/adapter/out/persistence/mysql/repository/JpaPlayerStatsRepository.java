package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mysql.repository;

import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mysql.entity.PlayerStatsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JpaPlayerStatsRepository extends JpaRepository<PlayerStatsEntity, String> {

    @Query("SELECT p FROM PlayerStatsEntity p ORDER BY p.wins DESC, p.totalGames ASC")
    List<PlayerStatsEntity> findAllOrderedByRanking();
}
