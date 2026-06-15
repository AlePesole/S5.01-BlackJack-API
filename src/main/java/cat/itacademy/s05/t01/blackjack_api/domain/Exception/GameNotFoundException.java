package cat.itacademy.s05.t01.blackjack_api.domain.Exception;

public class GameNotFoundException extends RuntimeException {
    public GameNotFoundException(String message) {
        super(message);
    }
}
