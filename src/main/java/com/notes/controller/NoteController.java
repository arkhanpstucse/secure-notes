package com.notes.controller;

import com.notes.dto.NoteDto;
import com.notes.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    /**
     * Create a new note. Owner is set to the authenticated user.
     * POST /api/notes
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteDto.Response createNote(
            @Valid @RequestBody NoteDto.Request request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return noteService.createNote(request, userDetails.getUsername());
    }

    /**
     * Get all notes owned by the authenticated user.
     * GET /api/notes
     */
    @GetMapping
    public List<NoteDto.Response> getMyNotes(
            @AuthenticationPrincipal UserDetails userDetails) {
        return noteService.getMyNotes(userDetails.getUsername());
    }

    /**
     * Get a specific note by ID (only if owned by the authenticated user).
     * GET /api/notes/{id}
     */
    @GetMapping("/{id}")
    public NoteDto.Response getNoteById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return noteService.getMyNoteById(id, userDetails.getUsername());
    }

    /**
     * Update a specific note by ID (only if owned by the authenticated user).
     * PUT /api/notes/{id}
     */
    @PutMapping("/{id}")
    public NoteDto.Response updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteDto.Request request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return noteService.updateNote(id, request, userDetails.getUsername());
    }

    /**
     * Delete a specific note by ID (only if owned by the authenticated user).
     * DELETE /api/notes/{id}
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        noteService.deleteMyNote(id, userDetails.getUsername());
    }
}
