package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.repository;

import cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.persistence.mongodb.document.GameDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoGameRepository extends MongoRepository<GameDocument, String> {}
