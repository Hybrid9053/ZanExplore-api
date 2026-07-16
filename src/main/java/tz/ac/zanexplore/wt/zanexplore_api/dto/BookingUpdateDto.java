package tz.ac.zanexplore.wt.zanexplore_api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record BookingUpdateDto(

        @NotNull(message = "touristId is required")
        Integer touristId,

        @NotNull(message = "serviceId is required")
        Integer serviceId,

        @NotNull(message = "bookingDate is required")
        LocalDate bookingDate
) {}
