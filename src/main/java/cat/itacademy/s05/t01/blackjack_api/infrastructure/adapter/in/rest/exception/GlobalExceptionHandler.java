package cat.itacademy.s05.t01.blackjack_api.infrastructure.adapter.in.rest.exception;

import cat.itacademy.s05.t01.blackjack_api.domain.Exception.GameAlreadyFinishedException;
import cat.itacademy.s05.t01.blackjack_api.domain.Exception.GameNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(GameNotFoundException.class)
    public ProblemDetail handleNotFound(GameNotFoundException ex) {
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        detail.setType(URI.create("/errors/game-not-found"));
        return detail;
    }

    @ExceptionHandler(GameAlreadyFinishedException.class)
    public ProblemDetail handleAlreadyFinished(GameAlreadyFinishedException ex) {
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        detail.setType(URI.create("/errors/game-already-finished"));
        return detail;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGeneric(Exception ex) {
        ProblemDetail detail = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred");
        detail.setType(URI.create("/errors/internal"));
        return detail;
    }
}
