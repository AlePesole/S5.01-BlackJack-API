package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.controller;

import cat.itacademy.s05.t01.blackjack_api.application.usecase.CreateGameUseCase;
import cat.itacademy.s05.t01.blackjack_api.application.usecase.GetGameUseCase;
import cat.itacademy.s05.t01.blackjack_api.application.usecase.HitUseCase;
import cat.itacademy.s05.t01.blackjack_api.application.usecase.StandUseCase;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.CreateGameRequest;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.GameResponse;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.mapper.GameResponseMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/games")
@Tag(name = "Games", description = "Blackjack game endpoints")
public class GameController {

    private final CreateGameUseCase createGame;
    private final GetGameUseCase getGame;
    private final HitUseCase hit;
    private final StandUseCase stand;

    public GameController(CreateGameUseCase createGame, GetGameUseCase getGame,
                          HitUseCase hit, StandUseCase stand) {
        this.createGame = createGame;
        this.getGame = getGame;
        this.hit = hit;
        this.stand = stand;
    }

    @Operation(summary = "Create a new game", description = "Deals initial hands to player and dealer")
    @PostMapping
    public ResponseEntity<GameResponse> createGame(
            @Valid @RequestBody CreateGameRequest request) {
        var view = createGame.execute(request.playerId());
        return ResponseEntity.status(HttpStatus.CREATED).body(GameResponseMapper.from(view));
    }

    @Operation(summary = "Get game state", description = "Returns the current state of the game. Dealer's second card is hidden while the game is in progress.")
    @GetMapping("/{id}")
    public ResponseEntity<GameResponse> getGame(
            @Parameter(description = "Game ID") @PathVariable String id) {
        var view = getGame.execute(id);
        return ResponseEntity.ok(GameResponseMapper.from(view));
    }

    @Operation(summary = "Hit", description = "Player draws a card. If the player busts (>21), the game ends immediately.")
    @PostMapping("/{id}/hit")
    public ResponseEntity<GameResponse> hit(
            @Parameter(description = "Game ID") @PathVariable String id) {
        var view = hit.execute(id);
        return ResponseEntity.ok(GameResponseMapper.from(view));
    }

    @Operation(summary = "Stand", description = "Player stands. Dealer resolves hand (draws until >= 17), then the winner is determined.")
    @PostMapping("/{id}/stand")
    public ResponseEntity<GameResponse> stand(
            @Parameter(description = "Game ID") @PathVariable String id) {
        var view = stand.execute(id);
        return ResponseEntity.ok(GameResponseMapper.from(view));
    }
}
