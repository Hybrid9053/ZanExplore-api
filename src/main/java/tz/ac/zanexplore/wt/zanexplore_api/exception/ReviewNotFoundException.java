package tz.ac.zanexplore.wt.zanexplore_api.exception;

public class ReviewNotFoundException extends RuntimeException {
    public ReviewNotFoundException(Integer id) {
        super("Review with id " + id + " was not found");
    }
}
