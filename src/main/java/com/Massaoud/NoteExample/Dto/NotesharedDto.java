package com.Massaoud.NoteExample.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NotesharedDto(
    @NotBlank(message = "Permission is required")
    String permission,
    @NotNull(message = "Note id is required")
    Integer note_id,
    @NotNull(message = "User id is required")
    Integer user_id
) {
  
}
