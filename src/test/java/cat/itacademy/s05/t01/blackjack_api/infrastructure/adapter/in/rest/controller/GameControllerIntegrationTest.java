package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.controller;

import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.CreateGameRequest;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.dto.GameResponse;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.CardData;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.GameDocument;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.repository.MongoGameRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.oneOf;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

import static cat.itacademy.s05.t01.blackjack_api.domain.model.Rank.*;
import static cat.itacademy.s05.t01.blackjack_api.domain.model.Suit.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class GameControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private MongoGameRepository mongoGameRepository;

    // Helpers
    /**
     * Builds a controlled game document that MongoGameRepository will return.
     * Cards: player 10+9=19, dealer 5+6=11 (in progress, no blackjack).
     */
    private GameDocument buildInProgressDocument(String gameId, String playerId) {
        var doc = new GameDocument();
        doc.setId(gameId);
        doc.setPlayerId(playerId);
        doc.setStatus(GameStatus.IN_PROGRESS);
        doc.setCreatedAt(java.time.Instant.now());
        doc.setFinishedAt(null);

        doc.setPlayerCards(List.of(
                new CardData(HEARTS, TEN),
                new CardData(HEARTS, NINE)
        ));
        doc.setDealerCards(List.of(
                new CardData(SPADES, FIVE),
                new CardData(SPADES, SIX)
        ));
        // Remaining deck: enough cards for dealer to draw
        doc.setDeckCards(List.of(
                new CardData(CLUBS, SEVEN),
                new CardData(CLUBS, TWO),
                new CardData(CLUBS, THREE)
        ));
        return doc;
    }

    // Tests
    @Test
    void createGame_returns201WithGameId() throws Exception {
        when(mongoGameRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        var request = new CreateGameRequest("player-1");

        MvcResult result = mockMvc.perform(post("/games")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.gameId").isNotEmpty())
                .andExpect(jsonPath("$.playerId").value("player-1"))
                .andExpect(jsonPath("$.playerHand.cards").isArray())
                .andReturn();

        var response = objectMapper.readValue(
                result.getResponse().getContentAsString(), GameResponse.class);
        assertThat(response.playerHand().cards()).hasSize(2);
    }

    @Test
    void getGame_afterCreate_returnsGame() throws Exception {
        String gameId = "test-game-id";
        var doc = buildInProgressDocument(gameId, "player-2");
        when(mongoGameRepository.findById(eq(gameId))).thenReturn(Optional.of(doc));

        mockMvc.perform(get("/games/{id}", gameId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.gameId").value(gameId))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void getGame_notFound_returns404() throws Exception {
        when(mongoGameRepository.findById(any())).thenReturn(Optional.empty());

        mockMvc.perform(get("/games/nonexistent-id"))
                .andExpect(status().isNotFound());
    }

    @Test
    void stand_finishesGame_withValidStatus() throws Exception {
        String gameId = "stand-game-id";
        var doc = buildInProgressDocument(gameId, "player-3");
        when(mongoGameRepository.findById(eq(gameId))).thenReturn(Optional.of(doc));
        when(mongoGameRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        mockMvc.perform(post("/games/{id}/stand", gameId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(
                        oneOf("PLAYER_WIN", "DEALER_WIN", "PUSH")));
    }

    @Test
    void hit_addsCardToPlayerHand() throws Exception {
        String gameId = "hit-game-id";
        var doc = buildInProgressDocument(gameId, "player-4");
        when(mongoGameRepository.findById(eq(gameId))).thenReturn(Optional.of(doc));
        when(mongoGameRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        MvcResult result = mockMvc.perform(post("/games/{id}/hit", gameId))
                .andExpect(status().isOk())
                .andReturn();

        var response = objectMapper.readValue(
                result.getResponse().getContentAsString(), GameResponse.class);
        // Player had 2 cards, now has 3 (or game finished if bust)
        assertThat(response.playerHand().cards().size()).isGreaterThanOrEqualTo(3);
    }

    @Test
    void hitOnFinishedGame_returns409() throws Exception {
        String gameId = "finished-game-id";
        var doc = buildInProgressDocument(gameId, "player-5");
        doc.setStatus(GameStatus.DEALER_WIN);
        when(mongoGameRepository.findById(eq(gameId))).thenReturn(Optional.of(doc));

        mockMvc.perform(post("/games/{id}/hit", gameId))
                .andExpect(status().isConflict());
    }

    @Test
    void ranking_returns200WithArray() throws Exception {
        mockMvc.perform(get("/ranking"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ranking").isArray());
    }
}