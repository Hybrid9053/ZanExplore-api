
package tz.ac.zanexplore.wt.zanexplore_api.exception;

public class PaymentNotFoundException extends RuntimeException {
    public PaymentNotFoundException(Integer id) {
        super("Payment with id " + id + " was not found");
    }
}