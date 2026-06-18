package com.Massaoud.NoteExample.Dto;

import java.time.LocalDate;

public record UserResponseDto(
    Integer id,
    String userName,
    LocalDate createdAt

) {
    
}
