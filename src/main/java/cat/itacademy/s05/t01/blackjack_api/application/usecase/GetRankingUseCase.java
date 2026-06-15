package cat.itacademy.s05.t01.blackjack_api.application.usecase;

import cat.itacademy.s05.t01.blackjack_api.application.dto.Mapper.RankingEntryMapper;
import cat.itacademy.s05.t01.blackjack_api.application.dto.RankingEntry;
import cat.itacademy.s05.t01.blackjack_api.domain.port.RankingRepository;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetRankingUseCase {

    private final RankingRepository rankingRepository;

    public GetRankingUseCase(RankingRepository rankingRepository) {
        this.rankingRepository = rankingRepository;
    }

    public List<RankingEntry> execute() {
        return rankingRepository.findRanking().stream()
                .map(RankingEntryMapper::toRankingEntry)
                .toList();
    }
}