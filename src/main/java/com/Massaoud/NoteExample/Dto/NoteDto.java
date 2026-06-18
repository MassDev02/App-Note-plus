package com.Massaoud.NoteExample.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NoteDto(
    
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 30, message = "the title must be between {min} and {max} caraters")
    String title,

    @NotBlank(message = "Contente is required")
    @Size(min = 3, message = "the title must be at least {min} caraters")
    String contente,
    @NotNull(message = "true or false")
    Boolean islocked,
    String notepassword,
    Integer user_id
) {
    
}
