package com.devnotes.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NoteResponseDTO {

    @NotNull(message = "id cannot be null")
    private Long id;

    @NotBlank(message = "title cannot be empty")
    private String title;

    private String content;

    @NotNull(message = "author cannot be null")
    private UserResponseDTO author;
}
