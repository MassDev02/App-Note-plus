package com.Massaoud.NoteExample.Controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Massaoud.NoteExample.Dto.NotesharedDto;
import com.Massaoud.NoteExample.Dto.NotesharedResponseDto;
import com.Massaoud.NoteExample.Services.NoteSharedService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api/vi/shares")
@RequiredArgsConstructor
public class NoteSharedController {
    private final NoteSharedService noteSharedService;

    @PostMapping
    public ResponseEntity<NotesharedResponseDto> shareNote(@Valid @RequestBody NotesharedDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(noteSharedService.shareNote(dto));
    }

    @GetMapping("/me")
    public ResponseEntity<List<NotesharedResponseDto>> getNotesSharedWithMe() {
        return ResponseEntity.ok(noteSharedService.getNotesSharedWithMe());
    }

    @GetMapping("/notes/{noteId}")
    public ResponseEntity<List<NotesharedResponseDto>> getSharesForMyNote(@PathVariable Integer noteId) {
        return ResponseEntity.ok(noteSharedService.getSharesForMyNote(noteId));
    }

    @PatchMapping("/{shareId}/permission")
    public ResponseEntity<NotesharedResponseDto> updatePermission(
            @PathVariable Integer shareId,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(noteSharedService.updatePermission(shareId, body.get("permission")));
    }

    @DeleteMapping("/{shareId}")
    public ResponseEntity<Void> revokeSharing(@PathVariable Integer shareId) {
        noteSharedService.revokeSharing(shareId);
        return ResponseEntity.noContent().build();
    }
}
