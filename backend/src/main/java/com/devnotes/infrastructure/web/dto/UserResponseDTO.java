package com.devnotes.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserResponseDTO {
    @NotNull(message = "Id cannot be null")
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    private String email;

}
