package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserLoginRequest {
    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
