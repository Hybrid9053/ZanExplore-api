package tz.ac.zanexplore.wt.zanexplore_api.dto;

import tz.ac.zanexplore.wt.zanexplore_api.entity.Service;

import java.math.BigDecimal;

public record ServiceResponseDto(
        Integer serviceId,
        Integer providerId,
        String category,
        BigDecimal price
) {
    public static ServiceResponseDto from(Service s) {
        return new ServiceResponseDto(s.getServiceId(), s.getProviderId(), s.getCategory(), s.getPrice());
    }
}
