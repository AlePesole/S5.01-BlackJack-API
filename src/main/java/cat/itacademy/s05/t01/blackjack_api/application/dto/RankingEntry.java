package cat.itacademy.s05.t01.blackjack_api.application.dto;

public record RankingEntry(
        String playerId,
        int wins,
        int losses,
        int pushes,
        int totalGames,
        double winRate
) {}
