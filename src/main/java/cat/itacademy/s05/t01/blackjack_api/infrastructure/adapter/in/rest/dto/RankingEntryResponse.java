package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

public record RankingEntryResponse(
        String playerId,
        int wins,
        int losses,
        int pushes,
        int totalGames,
        double winRate
) {}
