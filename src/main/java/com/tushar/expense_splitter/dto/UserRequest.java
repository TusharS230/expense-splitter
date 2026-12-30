package com.tushar.expense_splitter.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "User name cannot be empty")
        String name,

        @NotBlank(message = "User email cannot be blank")
        @Email(message = "User email must be valid")
        String email
) {
}
