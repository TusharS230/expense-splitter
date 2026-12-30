package com.tushar.expense_splitter.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public record UserPatchRequest(
        @Pattern(regexp = ".*\\S.*", message = "User name cannot be blank")
        String name,

        @Pattern(regexp = ".*\\S.*", message = "User email cannot be blank")
        @Email(message = "user email must be valid")
        String email
) {
}
