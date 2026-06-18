package com.Massaoud.NoteExample.Services;

import org.springframework.stereotype.Service;

import com.Massaoud.NoteExample.Dto.NotesharedDto;
import com.Massaoud.NoteExample.Dto.NotesharedResponseDto;
import com.Massaoud.NoteExample.Models.Note;
import com.Massaoud.NoteExample.Models.Noteshared;
import com.Massaoud.NoteExample.Models.User;

@Service
public class NoteSharedMapper {
    
    public Noteshared toNoteshared(NotesharedDto dto){
        Noteshared shared = new Noteshared();
        shared.setPermission(dto.permission().trim().toUpperCase());

        User user = new User();
        user.setId(dto.user_id());

        Note note = new Note();
        note.setId(dto.note_id());

        shared.setNote(note);
        shared.setUsersAllowed(user);
        

        return shared;
    }

    public NotesharedResponseDto toNotesharedResponseDto(Noteshared noteshared){
        return new NotesharedResponseDto(
            noteshared.getId(),
            noteshared.getPermission(),
            noteshared.getNote().getId(),
            noteshared.getNote().getTitle(),
            noteshared.getUsersAllowed().getId(),
            noteshared.getUsersAllowed().getEmail(),
            noteshared.getSharedAt()
        );
    }
}
