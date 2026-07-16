package tz.ac.zanexplore.wt.zanexplore_api.dto;

import tz.ac.zanexplore.wt.zanexplore_api.entity.Review;

public record ReviewResponseDto(
        Integer reviewId,
        Integer serviceId,
        Integer rating,
        String comment
) {
    public static ReviewResponseDto from(Review r) {
        return new ReviewResponseDto(r.getReviewId(), r.getServiceId(), r.getRating(), r.getComment());
    }
}
