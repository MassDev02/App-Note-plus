package com.Massaoud.NoteExample.Services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Massaoud.NoteExample.Dto.NoteDto;
import com.Massaoud.NoteExample.Dto.NoteResponseDto;
import com.Massaoud.NoteExample.Models.Note;
import com.Massaoud.NoteExample.Models.User;
import com.Massaoud.NoteExample.Repositories.NoteRepository;
import com.Massaoud.NoteExample.Repositories.NoteSharedRepository;
import com.Massaoud.NoteExample.Security.NoteUserDetails;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoteService {
    private final NoteMapper noteMapper;
    private final NoteRepository noteRepository;
    private final NoteSharedRepository noteSharedRepository;

    @Transactional
    public NoteResponseDto createNote(NoteDto dto) {
        User authenticatedUser = getAuthenticatedUser();

        Note note = noteMapper.toNote(dto);
        note.setUser(authenticatedUser);

        return noteMapper.toNoteResponseDto(noteRepository.save(note));
    }

    @Transactional(readOnly = true)
    public List<NoteResponseDto> getMyNotes() {
        User authenticatedUser = getAuthenticatedUser();

        return noteRepository.findByUser(authenticatedUser)
            .stream()
            .map(noteMapper::toNoteResponseDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<NoteResponseDto> getNotesByUser(Integer userId) {
        User authenticatedUser = getAuthenticatedUser();
        if (!authenticatedUser.getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can only view your own notes");
        }

        return noteRepository.findByUserId(userId)
            .stream()
            .map(noteMapper::toNoteResponseDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public NoteResponseDto getNote(Integer noteId) {
        User authenticatedUser = getAuthenticatedUser();
        Note note = getReadableNote(noteId, authenticatedUser.getId());

        return noteMapper.toNoteResponseDto(note);
    }

    @Transactional
    public NoteResponseDto updateNote(Integer noteId, NoteDto dto) {
        User authenticatedUser = getAuthenticatedUser();
        Note note = getWritableNote(noteId, authenticatedUser.getId());

        noteMapper.updateNote(note, dto);

        return noteMapper.toNoteResponseDto(noteRepository.save(note));
    }

    @Transactional
    public void deleteNote(Integer noteId) {
        User authenticatedUser = getAuthenticatedUser();
        Note note = getOwnedNote(noteId, authenticatedUser.getId());

        noteRepository.delete(note);
    }

    private Note getOwnedNote(Integer noteId, Integer userId) {
        return noteRepository.findByIdAndUserId(noteId, userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));
    }

    private Note getReadableNote(Integer noteId, Integer userId) {
        return noteRepository.findById(noteId)
            .filter(note -> note.getUser().getId().equals(userId)
                || noteSharedRepository.findByNoteIdAndUsersAllowedId(noteId, userId).isPresent())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));
    }

    private Note getWritableNote(Integer noteId, Integer userId) {
        return noteRepository.findById(noteId)
            .filter(note -> note.getUser().getId().equals(userId)
                || noteSharedRepository.findByNoteIdAndUsersAllowedIdAndPermission(noteId, userId, "WRITE").isPresent())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof NoteUserDetails userDetails)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication is required");
        }

        return userDetails.getUser();
    }
}
