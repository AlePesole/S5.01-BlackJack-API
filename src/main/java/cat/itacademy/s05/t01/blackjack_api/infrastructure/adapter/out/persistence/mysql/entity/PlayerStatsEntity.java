package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mysql.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "player_stats")
public class PlayerStatsEntity {

    @Id
    @Column(name = "player_id", nullable = false)
    private String playerId;

    @Column(nullable = false)
    private int wins;

    @Column(nullable = false)
    private int losses;

    @Column(nullable = false)
    private int pushes;

    @Column(name = "total_games", nullable = false)
    private int totalGames;

    public PlayerStatsEntity() {}

    public PlayerStatsEntity(String playerId) {
        this.playerId = playerId;
        this.wins = 0;
        this.losses = 0;
        this.pushes = 0;
        this.totalGames = 0;
    }

    public void recordWin() {
        wins++;
        totalGames++;
    }

    public void recordLoss() {
        losses++;
        totalGames++;
    }

    public void recordPush() {
        pushes++;
        totalGames++;
    }
}
