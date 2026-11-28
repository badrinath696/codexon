package com.badri.codexon.user.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "username required!")
        @Size(min=3, max=50 )
        String userName,

        @NotBlank
        @email(message = "enter proper email!")
        String email,

        @Size(min=3, max=70, message = "Password must be minimum 3 characters and Maximum 70 characters!")
        @NotBlank(message = "Password required, Please enter! ")
        String password
) {
}
