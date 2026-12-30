package com.tushar.expense_splitter.dto;

import jakarta.validation.constraints.NotBlank;

public record GroupRequest(
        @NotBlank(message = "group name cannot be empty")
        String name
) {
}
