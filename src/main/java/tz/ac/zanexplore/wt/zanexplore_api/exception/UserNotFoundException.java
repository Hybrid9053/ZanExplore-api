package tz.ac.zanexplore.wt.zanexplore_api.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Integer id) {
        super("User with id " + id + " was not found");
    }
}
