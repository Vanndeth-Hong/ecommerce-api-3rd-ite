package org.example.ite3rdecommerceapplication.features.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank(message = "Username is required.")
        String username,
        @NotBlank(message = "Password is required.")
        String password,
        @NotBlank(message = "Confirm Password is required and Could be the same.")
        String confirmedPassword,
        @NotBlank(message = "Email is required.")
        String email,
        @NotBlank(message = "Firstname is required.")
        String firstName,
        @NotBlank(message = "Lastname is required.")
        String lastName,
        @NotBlank(message = "Phone Number is required.")
        String phoneNumber
) {
}
