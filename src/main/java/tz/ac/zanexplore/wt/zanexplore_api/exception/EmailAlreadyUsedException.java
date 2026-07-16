package tz.ac.zanexplore.wt.zanexplore_api.exception;

public class EmailAlreadyUsedException extends RuntimeException {
    public EmailAlreadyUsedException(String email) {
        super("Email " + email + " is already in use");
    }
}
