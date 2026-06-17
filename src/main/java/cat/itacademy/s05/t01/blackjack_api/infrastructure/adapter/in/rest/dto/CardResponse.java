package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto;

public record CardResponse(
        String suit,
        String rank,
        int value) {
}