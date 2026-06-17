package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.repository;

import cat.itacademy.s05.t01.blackjack_api.domain.model.Game;
import cat.itacademy.s05.t01.blackjack_api.domain.port.GameRepository;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.GameDocument;
import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.mapper.GameDocumentMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MongoGameRepositoryAdapter implements GameRepository {

    private final MongoGameRepository mongoRepository;

    public MongoGameRepositoryAdapter(MongoGameRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Game save(Game game) {
        GameDocument doc = GameDocumentMapper.toDocument(game);
        mongoRepository.save(doc);
        return game;
    }

    @Override
    public Optional<Game> findById(String id) {
        return mongoRepository.findById(id).map(GameDocumentMapper::toDomain);
    }
}
