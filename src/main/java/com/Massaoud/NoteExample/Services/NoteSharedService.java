package com.Massaoud.NoteExample.Services;

import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Massaoud.NoteExample.Dto.NotesharedDto;
import com.Massaoud.NoteExample.Dto.NotesharedResponseDto;
import com.Massaoud.NoteExample.Models.Note;
import com.Massaoud.NoteExample.Models.Noteshared;
import com.Massaoud.NoteExample.Models.User;
import com.Massaoud.NoteExample.Repositories.NoteRepository;
import com.Massaoud.NoteExample.Repositories.NoteSharedRepository;
import com.Massaoud.NoteExample.Repositories.UserRepository;
import com.Massaoud.NoteExample.Security.NoteUserDetails;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoteSharedService {
    private static final Set<String> ALLOWED_PERMISSIONS = Set.of("READ", "WRITE");

    private final NoteSharedRepository noteSharedRepository;
    private final NoteRepository noteRepository;
    private final UserRepository userRepository;
    private final NoteSharedMapper noteSharedMapper;

    @Transactional
    public NotesharedResponseDto shareNote(NotesharedDto dto) {
        User authenticatedUser = getAuthenticatedUser();
        Note note = getOwnedNote(dto.note_id(), authenticatedUser.getId());
        User recipient = userRepository.findById(dto.user_id())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (authenticatedUser.getId().equals(recipient.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "You cannot share a note with yourself");
        }
        if (noteSharedRepository.existsByNoteIdAndUsersAllowedId(note.getId(), recipient.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Note is already shared with this user");
        }

        Noteshared shared = new Noteshared();
        shared.setPermission(normalizePermission(dto.permission()));
        shared.setNote(note);
        shared.setUsersAllowed(recipient);

        return noteSharedMapper.toNotesharedResponseDto(noteSharedRepository.save(shared));
    }

    @Transactional(readOnly = true)
    public List<NotesharedResponseDto> getSharesForMyNote(Integer noteId) {
        User authenticatedUser = getAuthenticatedUser();
        getOwnedNote(noteId, authenticatedUser.getId());

        return noteSharedRepository.findByNoteIdAndNoteUserId(noteId, authenticatedUser.getId())
            .stream()
            .map(noteSharedMapper::toNotesharedResponseDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<NotesharedResponseDto> getNotesSharedWithMe() {
        User authenticatedUser = getAuthenticatedUser();

        return noteSharedRepository.findByUsersAllowedId(authenticatedUser.getId())
            .stream()
            .map(noteSharedMapper::toNotesharedResponseDto)
            .toList();
    }

    @Transactional
    public NotesharedResponseDto updatePermission(Integer shareId, String permission) {
        User authenticatedUser = getAuthenticatedUser();
        Noteshared shared = getShareOwnedByUser(shareId, authenticatedUser.getId());

        shared.setPermission(normalizePermission(permission));

        return noteSharedMapper.toNotesharedResponseDto(noteSharedRepository.save(shared));
    }

    @Transactional
    public void revokeSharing(Integer shareId) {
        User authenticatedUser = getAuthenticatedUser();
        Noteshared shared = getShareOwnedByUser(shareId, authenticatedUser.getId());

        noteSharedRepository.delete(shared);
    }

    @Transactional(readOnly = true)
    public boolean canReadNote(Integer noteId, Integer userId) {
        return noteRepository.findByIdAndUserId(noteId, userId).isPresent()
            || noteSharedRepository.findByNoteIdAndUsersAllowedId(noteId, userId).isPresent();
    }

    @Transactional(readOnly = true)
    public boolean canWriteNote(Integer noteId, Integer userId) {
        return noteRepository.findByIdAndUserId(noteId, userId).isPresent()
            || noteSharedRepository.findByNoteIdAndUsersAllowedId(noteId, userId)
                .map(shared -> "WRITE".equals(shared.getPermission()))
                .orElse(false);
    }

    private Note getOwnedNote(Integer noteId, Integer userId) {
        return noteRepository.findByIdAndUserId(noteId, userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));
    }

    private Noteshared getShareOwnedByUser(Integer shareId, Integer userId) {
        return noteSharedRepository.findByIdAndNoteUserId(shareId, userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Share not found"));
    }

    private String normalizePermission(String permission) {
        if (permission == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Permission is required");
        }

        String normalizedPermission = permission.trim().toUpperCase();
        if (!ALLOWED_PERMISSIONS.contains(normalizedPermission)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Permission must be READ or WRITE");
        }

        return normalizedPermission;
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof NoteUserDetails userDetails)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication is required");
        }

        return userDetails.getUser();
    }
}
