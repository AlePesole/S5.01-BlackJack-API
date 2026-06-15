package cat.itacademy.s05.t01.blackjack_api.domain.Exception;

public class GameAlreadyFinishedException extends RuntimeException {
    public GameAlreadyFinishedException(String message) {
        super(message);
    }
}
