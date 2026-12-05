package com.fsd.usermanagement.dto;

import jakarta.validation.constraints.*;

public record UserRequest(
        @NotBlank(message = "Name is required") String name,
        @NotBlank(message = "Email is required") @Email(message = "Email must be valid") String email,
        @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits") String phone,
        @NotBlank(message = "Role is required") String role) {
}
