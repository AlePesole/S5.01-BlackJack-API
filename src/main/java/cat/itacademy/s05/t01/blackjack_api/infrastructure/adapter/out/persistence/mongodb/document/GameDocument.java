package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document;

import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Document(collection = "games")
public class GameDocument {

    @Id
    private String id;
    private String playerId;
    private List<CardData> deckCards;
    private List<CardData> playerCards;
    private List<CardData> dealerCards;
    private GameStatus status;
    private Instant createdAt;
    private Instant finishedAt;

    public GameDocument() {}

    public GameDocument(String id, String playerId, List<CardData> deckCards,
                        List<CardData> playerCards, List<CardData> dealerCards,
                        GameStatus status, Instant createdAt, Instant finishedAt) {
        this.id = id;
        this.playerId = playerId;
        this.deckCards = deckCards;
        this.playerCards = playerCards;
        this.dealerCards = dealerCards;
        this.status = status;
        this.createdAt = createdAt;
        this.finishedAt = finishedAt;
    }
}
