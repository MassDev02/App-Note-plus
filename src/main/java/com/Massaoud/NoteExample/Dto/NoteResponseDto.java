package com.Massaoud.NoteExample.Dto;

import java.time.LocalDate;

public record NoteResponseDto(
    Integer id,
    String title,
    String contente,
    LocalDate createAt,
    LocalDate updatedAt
) {
    
}
