package tz.ac.zanexplore.wt.zanexplore_api.dto;

import tz.ac.zanexplore.wt.zanexplore_api.entity.Booking;

import java.time.LocalDate;

public record BookingResponseDto(
        Integer bookingId,
        Integer touristId,
        Integer serviceId,
        LocalDate bookingDate
) {
    public static BookingResponseDto from(Booking b) {
        return new BookingResponseDto(b.getBookingId(), b.getTouristId(), b.getServiceId(), b.getBookingDate());
    }
}
