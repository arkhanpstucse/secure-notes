package com.notes.service;

import com.notes.dto.NoteDto;
import com.notes.entity.Note;
import com.notes.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;

    // ── USER operations ──────────────────────────────────────────────────────

    public NoteDto.Response createNote(NoteDto.Request request, String username) {
        Note note = new Note(null, request.getTitle(), request.getContent(), username);
        Note saved = noteRepository.save(note);
        return toResponse(saved);
    }

    public List<NoteDto.Response> getMyNotes(String username) {
        return noteRepository.findByOwnerUsername(username)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public NoteDto.Response getMyNoteById(Long id, String username) {
        Note note = noteRepository.findByIdAndOwnerUsername(id, username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found or does not belong to you"));
        return toResponse(note);
    }

    public NoteDto.Response updateNote(Long id, NoteDto.Request request, String username) {
        Note note = noteRepository.findByIdAndOwnerUsername(id, username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found or does not belong to you"));
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        return toResponse(noteRepository.save(note));
    }

    public void deleteMyNote(Long id, String username) {
        Note note = noteRepository.findByIdAndOwnerUsername(id, username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found or does not belong to you"));
        noteRepository.delete(note);
    }

    // ── ADMIN operations ─────────────────────────────────────────────────────

    public List<NoteDto.Response> getAllNotes() {
        return noteRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public void deleteAnyNote(Long id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found"));
        noteRepository.delete(note);
    }

    // ── Helper ───────────────────────────────────────────────────────────────

    private NoteDto.Response toResponse(Note note) {
        return new NoteDto.Response(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getOwnerUsername()
        );
    }
}
