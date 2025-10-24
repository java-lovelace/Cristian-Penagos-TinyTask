package com.cpfire.tynitasks.Controller.Dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTodoRequest(
        @NotNull(message = "Title is required, must not empty")
        @Size(min = 3, message = "Title must be at least 3 characters long")
        String title
) {}
