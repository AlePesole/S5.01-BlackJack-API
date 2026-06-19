# Blackjack-API

A single-player Blackjack REST API built with **Java 21**, **Spring Boot 3**, **MongoDB**, and **MySQL**, following **hexagonal architecture** (ports & adapters).

---

## Table of Contents

1. [Objective](#objective)
2. [Blackjack Rules Implemented](#blackjack-rules-implemented)
3. [Tech Stack](#tech-stack)
4. [Project Structure](#project-structure)
5. [Domain Model](#domain-model)
6. [Why MongoDB and MySQL](#why-mongodb-and-mysql)
7. [Domain Events](#domain-events)
8. [Running Locally](#running-locally)
9. [Configuration](#configuration)
10. [Swagger / OpenAPI](#swagger--openapi)
11. [Running Tests](#running-tests)
12. [Postman Examples](#postman-examples)

---

## Objective

Design and implement a backend API for a single-player Blackjack game, applying:

- **Rich domain model** — game rules live inside the domain, not in services.
- **Hexagonal architecture** — domain defines ports; infrastructure provides adapters.
- **Dual persistence** — MongoDB for mutable game state, MySQL for derived statistics.
- **Domain events** — decoupled propagation of side effects (ranking updates).

---

## Blackjack Rules Implemented

### Initial deal
- Player and dealer each receive **2 cards**.
- The dealer's **second card is hidden** from the player while the game is in progress.

### Blackjack (natural 21)
- If either player or dealer holds **Ace + 10-value card** on the initial deal, the game resolves immediately:
  - Player Blackjack only → `PLAYER_WIN`
  - Dealer Blackjack only → `DEALER_WIN`
  - Both Blackjack → `PUSH`

### Hit
- The player draws one card.
- If the player's total **exceeds 21**, they **bust** and the game ends with `DEALER_WIN`.

### Stand
- The dealer reveals the hidden card and draws until their total is **≥ 17** (dealer stands on soft 17).
- Result is then determined by comparing totals.

### Ace valuation
- An Ace counts as **11** unless that would cause a bust, in which case it counts as **1**.
- Multiple aces are handled correctly.

### Result resolution
| Condition | Result |
|-----------|--------|
| Player busts | `DEALER_WIN` |
| Dealer busts | `PLAYER_WIN` |
| Player total > Dealer total | `PLAYER_WIN` |
| Dealer total > Player total | `DEALER_WIN` |
| Totals equal | `PUSH` |

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 21 |
| Framework | Spring Boot 3.5.15 |
| Build | Maven |
| Game state (mutable) | MongoDB 7 |
| Derived stats | MySQL 8.3 |
| API docs | SpringDoc OpenAPI 2 / Swagger UI |
| Tests | JUnit 5, Mockito, MockMvc, H2 |
| Infrastructure | Docker + Docker Compose |

---

## Project Structure

```
src/
├── main/java/cat/itacademy/s05/t01/blackjack_api/
│   ├── BlackjackApiApplication.java
│   ├── application/
│   │   ├── dto/
│   │   │   ├── CardView.java
│   │   │   ├── CreteGameRequest.java
│   │   │   ├── DealerHandView.java
│   │   │   ├── GameView.java
│   │   │   ├── HandView.java
│   │   │   ├── RankingEntry.java
│   │   │   └── Mapper/
│   │   │       ├── CardViewMapper.java
│   │   │       ├── DealerViewMapper.java
│   │   │       ├── GameViewMapper.java
│   │   │       ├── HandViewMapper.java
│   │   │       └── RankingEntryMapper.java
│   │   └── usecase/
│   │       ├── CreateGameUseCase.java
│   │       ├── GetGameUseCase.java
│   │       ├── GetRankingUseCase.java
│   │       ├── HitUseCase.java
│   │       └── StandUseCase.java
│   ├── domain/
│   │   ├── event/
│   │   │   ├── DomainEvent.java
│   │   │   ├── GameFinishedEvent.java
│   │   │   └── GameStartedEvent.java
│   │   ├── Exception/
│   │   │   ├── EmptyDeckException.java
│   │   │   ├── GameAlreadyFinishedException.java
│   │   │   └── GameNotFoundException.java
│   │   ├── model/
│   │   │   ├── Card.java
│   │   │   ├── Deck.java
│   │   │   ├── DeckShuffler.java
│   │   │   ├── Game.java
│   │   │   ├── GameStatus.java
│   │   │   ├── Hand.java
│   │   │   ├── PlayerStats.java
│   │   │   ├── Rank.java
│   │   │   └── Suit.java
│   │   └── port/
│   │       ├── DomainEventPublisher.java
│   │       ├── GameRepository.java
│   │       └── RankingRepository.java
│   └── infrastructure/
│       ├── adapter/
│       │   ├── in/rest/
│       │   │   ├── controller/
│       │   │   │   ├── GameController.java
│       │   │   │   └── RankingController.java
│       │   │   ├── dto/
│       │   │   │   ├── CardResponse.java
│       │   │   │   ├── CreateGameRequest.java
│       │   │   │   ├── DealerHandResponse.java
│       │   │   │   ├── GameResponse.java
│       │   │   │   ├── HandResponse.java
│       │   │   │   ├── RankingEntryResponse.java
│       │   │   │   └── RankingResponse.java
│       │   │   ├── exception/
│       │   │   │   └── GlobalExceptionHandler.java
│       │   │   └── mapper/
│       │   │       ├── CardResponseMapper.java
│       │   │       ├── DealerHandResponseMapper.java
│       │   │       ├── GameResponseMapper.java
│       │   │       ├── HandResponseMapper.java
│       │   │       └── RankingEntryResponseMapper.java
│       │   └── out/
│       │       ├── event/
│       │       │   ├── GameFinishedEventListener.java
│       │       │   └── SpringDomainEventPublisher.java
│       │       └── persistence/
│       │           ├── mongodb/
│       │           │   ├── document/
│       │           │   │   ├── CardData.java
│       │           │   │   └── GameDocument.java
│       │           │   ├── mapper/
│       │           │   │   ├── CardDataMapper.java
│       │           │   │   └── GameDocumentMapper.java
│       │           │   └── repository/
│       │           │       ├── MongoGameRepository.java
│       │           │       └── MongoGameRepositoryAdapter.java
│       │           └── mysql/
│       │               ├── entity/
│       │               │   └── PlayerStatsEntity.java
│       │               └── repository/
│       │                   ├── JpaPlayerStatsRepository.java
│       │                   └── MySqlRankingRepositoryAdapter.java
│       └── config/
│           ├── AppConfig.java
│           └── OpenApiConfig.java
└── test/java/cat/itacademy/s05/t01/blackjack_api/
    ├── BlackjackApiApplicationTests.java
    ├── application/usecase/
    │   └── CreateGameUseCaseTest.java
    ├── domain/model/
    │   ├── GameTest.java
    │   └── HandTest.java
    └── infrastructure/adapter/in/rest/controller/
        └── GameControllerIntegrationTest.java
```

---

## Domain Model

### `Game` — Aggregate Root

`Game` is the central aggregate. It owns:

- The **deck** (remaining cards — needed to resume the game exactly)
- The **player's hand** and **dealer's hand**
- The **game status**

All business rules are enforced inside `Game`:

- `Game.start()` shuffles the deck and deals two cards each.
- `game.hit()` draws a card for the player and checks for bust.
- `game.stand()` runs the dealer's draw loop and resolves the result.

The aggregate emits **domain events** (`GameStartedEvent`, `GameFinishedEvent`) as a side effect and exposes them via `pullDomainEvents()`, keeping the domain decoupled from any event infrastructure.

### `Hand`

Encapsulates card collection and **ace-aware value calculation**. Aces start as 11 and are reduced to 1 as needed to avoid bust.

### `Deck`

A 52-card collection. `Deck.standard()` creates a sorted deck; `shuffle()` randomises it. `deal()` removes and returns the top card. Storing the remaining deck in MongoDB is what makes the game resumable between HTTP calls.

### Information hiding

`DealerViewMapper` masks the dealer's cards while the game is in progress — only the first card is visible. This rule lives at the application boundary, not in the domain, because it is a projection concern (what the _client_ sees), not a game rule.

---

## Why MongoDB and MySQL

### MongoDB — game state

Game state is **mutable, document-shaped, and needs to be resumed between requests**. The `Game` aggregate maps naturally to a single BSON document: the remaining deck, both hands, and the status are all updated together atomically. There is no relational structure to exploit. MongoDB's flexible schema also makes it easy to evolve the document without migrations.

### MySQL — derived statistics

Once a game finishes it is **immutable**. The ranking (`PlayerStatsEntity`) is simple tabular data: wins, losses, pushes per player. This is exactly what a relational database is optimised for — aggregations, ordering, and consistent updates via row-level locking. JPA/Hibernate auto-generates the schema and keeps queries readable.

---

## Domain Events

### `GameStartedEvent`

Emitted by `Game.start()`. Currently logged; can be extended to trigger analytics or notifications.

### `GameFinishedEvent`

Emitted whenever a game ends (bust, stand, or Blackjack). Carries:

- `gameId`, `playerId`
- `result` (PLAYER_WIN / DEALER_WIN / PUSH)
- `playerFinalValue`, `dealerFinalValue`
- `occurredAt`

---

## Running Locally

### Prerequisites

- Docker & Docker Compose
- Java 21 + Maven (if running without Docker)

### With Docker Compose (recommended)

```bash
# Start MongoDB + MySQL + the application
docker-compose up --build

# Application starts on http://localhost:8080
```

### Without Docker (databases only)

```bash
# Start only the databases
docker-compose up mongodb mysql

# Run the app
./mvnw spring-boot:run
```

---

## Configuration

All configuration lives in `src/main/resources/application.properties`.

| Property | Default | Description |
|----------|---------|-------------|
| `spring.data.mongodb.uri` | `mongodb://localhost:27017/blackjack` | MongoDB connection |
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/blackjack` | MySQL connection |
| `spring.datasource.username` | `blackjack` | MySQL user |
| `spring.datasource.password` | `blackjack` | MySQL password |

Override with environment variables when using Docker:

```bash
SPRING_DATA_MONGODB_URI=mongodb://mongodb:27017/blackjack
SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/blackjack?createDatabaseIfNotExist=true
```

---

## Swagger / OpenAPI

Once the application is running, navigate to:

```
http://localhost:8080/swagger-ui/index.html#/
```

### Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/games` | Create a new game |
| `GET` | `/games/{id}` | Get current game state |
| `POST` | `/games/{id}/hit` | Player draws a card |
| `POST` | `/games/{id}/stand` | Player stands; game resolves |
| `GET` | `/ranking` | Player statistics from MySQL |

### Error responses

All errors follow [RFC 9457 Problem Details](https://www.rfc-editor.org/rfc/rfc9457):

| Status | Trigger |
|--------|---------|
| `404 Not Found` | Game ID does not exist |
| `409 Conflict` | Action on an already-finished game |
| `500 Internal Server Error` | Unexpected error |

---

## Running Tests

```bash
# All tests (unit + integration)
./mvnw test

```

Integration tests use:
- **H2 in-memory database** — no external MySQL needed.

## Postman Examples

### POST /games — Create new game

**Method:** `POST`
**URL:** `http://localhost:8080/games`
**Headers:**
```
Content-Type: application/json
```
**Body:**
```json
{
  "playerId": "player-1"
}
```

---

### GET /games/{gameId} — Check game status

**Method:** `GET`
**URL:** `http://localhost:8080/games/2a0ebc7a-3dbe-4f29-9385-1c5db0cbfe81`

---

### POST /games/{gameId}/hit — Hit

**Method:** `POST`
**URL:** `http://localhost:8080/games/2a0ebc7a-3dbe-4f29-9385-1c5db0cbfe81/hit`


---

### POST /games/{gameId}/stand — Stand

**Method:** `POST`
**URL:** `http://localhost:8080/games/2a0ebc7a-3dbe-4f29-9385-1c5db0cbfe81/stand`

---

### GET /ranking — Check ranking

**Method:** `GET`
**URL:** `http://localhost:8080/ranking`

---