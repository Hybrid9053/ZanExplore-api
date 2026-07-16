package tz.ac.zanexplore.wt.zanexplore_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserCreateDto(

        @NotBlank(message = "full name is required")
        @Size(min = 2, max = 100)
        String fullName,

        @NotBlank(message = "email is required")
        @Email(message = "email must be a valid address")
        String email,

        @NotBlank(message = "password is required")
        @Size(min = 6, message = "password must be at least 6 characters")
        String password,

        @NotBlank
        @Pattern(regexp = "TOURIST|PROVIDER|ADMIN", message = "role must be TOURIST, PROVIDER, or ADMIN")
        String role
) {}
