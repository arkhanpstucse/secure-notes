package com.notes.controller;

import com.notes.dto.NoteDto;
import com.notes.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final NoteService noteService;

    /**
     * Get ALL notes in the system, including their IDs and owner.
     * GET /api/admin/notes
     */
    @GetMapping("/notes")
    public List<NoteDto.Response> getAllNotes() {
        return noteService.getAllNotes();
    }

    /**
     * Delete ANY note by ID, regardless of the owner.
     * DELETE /api/admin/notes/{id}
     */
    @DeleteMapping("/notes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteAnyNote(id);
    }
}
