package cat.itacademy.s05.t01.blackjack_api.domain.model;

public record PlayerStats(
        String playerId,
        int wins,
        int losses,
        int pushes,
        int totalGames
) {
    public double winRate() {
        return totalGames == 0 ? 0.0 : (double) wins / totalGames * 100;
    }
}
