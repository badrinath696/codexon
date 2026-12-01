package com.badri.codexon.user.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrationRequest(

        @NotBlank(message = "username required!")
        @Size(min=3, max=50 )
        String userName,

        @NotBlank
        @Email(message = "enter proper email!")
        String email,

        @Size(min=8, max=72, message = "Password must be minimum 8 characters and Maximum 72 characters!")
        @NotBlank(message = "Password required, Please enter! ")
        String password
) {
}
