package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.controller;

import cat.itacademy.s05.t01.blackjack_api.application.usecase.GetRankingUseCase;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.RankingResponse;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper.RankingEntryResponseMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ranking")
@Tag(name = "Ranking", description = "Player statistics")
public class RankingController {

    private final GetRankingUseCase getRanking;

    public RankingController(GetRankingUseCase getRanking) {
        this.getRanking = getRanking;
    }

    @Operation(summary = "Get player ranking", description = "Returns stats derived from finished games (persisted in MySQL), ordered by wins.")
    @GetMapping
    public ResponseEntity<RankingResponse> getRanking() {
        var entries = getRanking.execute().stream()
                .map(RankingEntryResponseMapper::from)
                .toList();
        return ResponseEntity.ok(new RankingResponse(entries));
    }
}