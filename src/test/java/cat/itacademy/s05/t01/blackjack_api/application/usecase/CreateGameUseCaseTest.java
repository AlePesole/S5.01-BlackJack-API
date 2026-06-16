package cat.itacademy.s05.t01.blackjack_api.application.usecase;

import cat.itacademy.s05.t01.blackjack_api.application.dto.GameView;
import cat.itacademy.s05.t01.blackjack_api.domain.model.DeckShuffler;
import cat.itacademy.s05.t01.blackjack_api.domain.model.GameStatus;
import cat.itacademy.s05.t01.blackjack_api.domain.port.DomainEventPublisher;
import cat.itacademy.s05.t01.blackjack_api.domain.port.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateGameUseCaseTest {

    @Mock
    private GameRepository gameRepository;

    @Mock
    private DomainEventPublisher eventPublisher;

    private final DeckShuffler deckShuffler = DeckShuffler.noOp();

    private CreateGameUseCase useCase;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        useCase = new CreateGameUseCase(gameRepository, eventPublisher, deckShuffler);
    }

    @Test
    void createGameReturnsViewWithPlayerIdAndTwoCardsEach() {
        when(gameRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        GameView view = useCase.execute("player-1");

        assertThat(view.playerId()).isEqualTo("player-1");
        assertThat(view.gameId()).isNotBlank();
        assertThat(view.playerHand().cards()).hasSize(2);
        assertThat(view.dealerHand().visibleCards()).hasSize(2);
    }

    @Test
    void createGameSavesAndPublishesEvents() {
        when(gameRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        useCase.execute("player-1");

        verify(gameRepository, times(1)).save(any());
        verify(eventPublisher, atLeastOnce()).publish(any());
    }

    @Test
    void dealerSecondCardIsHiddenWhileInProgress() {
        when(gameRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        GameView view = useCase.execute("player-1");

        if (view.status() == GameStatus.IN_PROGRESS) {
            var dealerCards = view.dealerHand().visibleCards();
            assertThat(dealerCards.get(0).suit()).isNotEqualTo("HIDDEN");
            assertThat(dealerCards.get(1).suit()).isEqualTo("HIDDEN");
        }
    }
}