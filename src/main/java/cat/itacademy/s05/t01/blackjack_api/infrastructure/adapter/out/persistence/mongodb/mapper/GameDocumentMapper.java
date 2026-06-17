package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.mapper;

import cat.itacademy.s05.t01.blackjack_api.domain.model.Deck;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Game;
import cat.itacademy.s05.t01.blackjack_api.domain.model.Hand;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.GameDocument;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.CardData;

import java.util.List;

public class GameDocumentMapper {
    public static GameDocument toDocument(Game game) {
        List<CardData> deckCards = game.getDeck().getCards().stream()
                .map(CardDataMapper::from).toList();
        List<CardData> playerCards = game.getPlayerHand().getCards().stream()
                .map(CardDataMapper::from).toList();
        List<CardData> dealerCards = game.getDealerHand().getCards().stream()
                .map(CardDataMapper::from).toList();

        return new GameDocument(
                game.getId(),
                game.getPlayerId(),
                deckCards,
                playerCards,
                dealerCards,
                game.getStatus(),
                game.getCreatedAt(),
                game.getFinishedAt()
        );
    }

    public static Game toDomain(GameDocument doc) {
        Deck deck = Deck.of(doc.getDeckCards().stream()
                .map(CardDataMapper::toDomain).toList());

        Hand playerHand = new Hand(doc.getPlayerCards().stream()
                .map(CardDataMapper::toDomain).toList());

        Hand dealerHand = new Hand(doc.getDealerCards().stream()
                .map(CardDataMapper::toDomain).toList());

        return Game.reconstitute(
                doc.getId(),
                doc.getPlayerId(),
                deck,
                playerHand,
                dealerHand,
                doc.getStatus(),
                doc.getCreatedAt(),
                doc.getFinishedAt()
        );
    }
}
