package andreasaderi.L3.exceptions;

public class EmailAlreadyInUseException extends RuntimeException {
    public EmailAlreadyInUseException(String email) {
        super("Email " + email + " already in use");
    }
}
