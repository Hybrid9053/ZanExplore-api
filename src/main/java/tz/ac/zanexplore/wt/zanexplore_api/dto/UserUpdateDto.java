package tz.ac.zanexplore.wt.zanexplore_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserUpdateDto(

        @NotBlank @Size(min = 2, max = 100)
        String fullName,

        @NotBlank @Email
        String email,

        @NotBlank
        @Pattern(regexp = "TOURIST|PROVIDER|ADMIN")
        String role
) {}
