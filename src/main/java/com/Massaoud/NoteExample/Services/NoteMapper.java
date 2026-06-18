package com.Massaoud.NoteExample.Services;

import org.springframework.stereotype.Service;

import com.Massaoud.NoteExample.Config.SecurityConfig;
import com.Massaoud.NoteExample.Dto.NoteDto;
import com.Massaoud.NoteExample.Dto.NoteResponseDto;
import com.Massaoud.NoteExample.Models.Note;
import com.Massaoud.NoteExample.Models.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoteMapper {
    
    private final SecurityConfig securityConfig;

    public Note toNote(NoteDto dto){
        Note note = new Note();
        note.setTitle(dto.title());
        note.setContent(dto.contente());
        note.setIslocked(dto.islocked());
        if(Boolean.TRUE.equals(dto.islocked()) && dto.notepassword() != null && !dto.notepassword().isBlank()){
            note.setNotepassword(securityConfig.passwordEncoder().encode(dto.notepassword()));
        }
        if(dto.user_id() != null){
            User user = new User();
            user.setId(dto.user_id());
            note.setUser(user);
        }

        return note;
    }

    public void updateNote(Note note, NoteDto dto){
        note.setTitle(dto.title());
        note.setContent(dto.contente());
        note.setIslocked(dto.islocked());
        if(Boolean.TRUE.equals(dto.islocked()) && dto.notepassword() != null && !dto.notepassword().isBlank()){
            note.setNotepassword(securityConfig.passwordEncoder().encode(dto.notepassword()));
        }
        if(Boolean.FALSE.equals(dto.islocked())){
            note.setNotepassword(null);
        }
    }

    public NoteResponseDto toNoteResponseDto(Note note){
        return new NoteResponseDto(
            note.getId(),
            note.getTitle(),
            note.getContent(),
            note.getCreatedAt().toLocalDate(),
            note.getUpdatedAt().toLocalDate()
        );
    }
}
