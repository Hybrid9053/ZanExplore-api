package tz.ac.zanexplore.wt.zanexplore_api.dto;

import tz.ac.zanexplore.wt.zanexplore_api.entity.Payment;

import java.math.BigDecimal;

public record PaymentResponseDto(
        Integer paymentId,
        Integer bookingId,
        BigDecimal amount
) {
    public static PaymentResponseDto from(Payment p) {
        return new PaymentResponseDto(p.getPaymentId(), p.getBookingId(), p.getAmount());
    }
}
