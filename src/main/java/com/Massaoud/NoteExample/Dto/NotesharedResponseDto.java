package com.Massaoud.NoteExample.Dto;

import java.time.LocalDateTime;

public record NotesharedResponseDto(
    Integer id,
    String permission,
    Integer note_id,
    String note_title,
    Integer user_id,
    String user_email,
    LocalDateTime sharedAt
) {
    
}
