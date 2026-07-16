package tz.ac.zanexplore.wt.zanexplore_api.exception;

public class ServiceNotFoundException extends RuntimeException {
    public ServiceNotFoundException(Integer id) {
        super("Service with id " + id + " was not found");
    }
}
