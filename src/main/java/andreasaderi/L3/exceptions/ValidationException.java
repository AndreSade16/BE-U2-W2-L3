package andreasaderi.L3.exceptions;

import lombok.Getter;

import java.util.List;

@Getter
public class ValidationException extends RuntimeException {

    private List<String> errors;

    public ValidationException(List<String> errors) {

        super("Errors with payload");
        this.errors = errors;

    }
}
