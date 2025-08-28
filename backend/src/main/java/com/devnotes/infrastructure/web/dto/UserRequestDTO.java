package com.devnotes.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDTO {
    @NotBlank(message = "Name cannot be empty")
    private String name;

    private String email;

    @NotBlank(message = "Password cannot be empty")
    private String password;
}
