package tz.ac.zanexplore.wt.zanexplore_api.dto;

import tz.ac.zanexplore.wt.zanexplore_api.entity.User;

public record UserResponseDto(
        Integer userId,
        String fullName,
        String email,
        String role
) {
    public static UserResponseDto from(User u) {
        return new UserResponseDto(u.getUserId(), u.getFullName(), u.getEmail(), u.getRole());
    }
}
