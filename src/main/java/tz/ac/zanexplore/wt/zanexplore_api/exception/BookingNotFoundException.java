package tz.ac.zanexplore.wt.zanexplore_api.exception;

public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(Integer id) {
        super("Booking with id " + id + " was not found");
    }
}
