package cat.itacademy.s05.t01.blackjack_api.domain.Exception;

public class EmptyDeckException extends RuntimeException {
    public EmptyDeckException(String message) {
        super(message);
    }
}
