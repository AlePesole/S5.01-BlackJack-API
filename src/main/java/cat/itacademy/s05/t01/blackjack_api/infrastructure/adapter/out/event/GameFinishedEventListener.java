package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.out.event;

import cat.itacademy.s05.t01.blackjack_api.domain.event.GameFinishedEvent;
import cat.itacademy.s05.t01.blackjack_api.domain.port.RankingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class GameFinishedEventListener {

    private static final Logger log = LoggerFactory.getLogger(GameFinishedEventListener.class);

    private final RankingRepository rankingRepository;

    public GameFinishedEventListener(RankingRepository rankingRepository) {
        this.rankingRepository = rankingRepository;
    }

    @EventListener
    public void onGameFinished(GameFinishedEvent event) {
        log.info("GameFinished event received for game={} player={} result={}",
                event.gameId(), event.playerId(), event.result());
        rankingRepository.recordFinishedGame(event);
    }
}
