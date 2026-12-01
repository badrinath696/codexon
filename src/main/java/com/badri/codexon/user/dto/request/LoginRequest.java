package com.badri.codexon.user.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

        @NotBlank
        @Size(max=256)
        @Email(message = "Enter valid email!")
        String email,

        @NotBlank
        @Size(min=3, max=70)
        String password
) {
}
