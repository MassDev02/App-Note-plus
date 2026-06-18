package com.Massaoud.NoteExample.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Massaoud.NoteExample.Dto.NoteDto;
import com.Massaoud.NoteExample.Dto.NoteResponseDto;
import com.Massaoud.NoteExample.Services.NoteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/vi/notes")
public class NoteController {
    private final NoteService noteService;

    @PostMapping
    public ResponseEntity<NoteResponseDto> createNote(@Valid @RequestBody NoteDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.createNote(dto));
    }

    @GetMapping
    public ResponseEntity<List<NoteResponseDto>> getMyNotes() {
        return ResponseEntity.ok(noteService.getMyNotes());
    }

    @GetMapping("/{noteId}")
    public ResponseEntity<NoteResponseDto> getNote(@PathVariable Integer noteId) {
        return ResponseEntity.ok(noteService.getNote(noteId));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<NoteResponseDto>> getNotesByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(noteService.getNotesByUser(userId));
    }

    @PutMapping("/{noteId}")
    public ResponseEntity<NoteResponseDto> updateNote(
            @PathVariable Integer noteId,
            @Valid @RequestBody NoteDto dto) {
        return ResponseEntity.ok(noteService.updateNote(noteId, dto));
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<Void> deleteNote(@PathVariable Integer noteId) {
        noteService.deleteNote(noteId);
        return ResponseEntity.noContent().build();
    }

}
