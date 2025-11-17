package com.notes.application.service;

import com.notes.domain.model.Note;
import com.notes.infrastructure.repository.NoteRepository;
import com.notes.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class NoteService {
    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public Note createNote(String title, String content) {
        Note note = new Note(title, content);
        return repository.save(note);
    }

    public Optional<Note> getNoteById(UUID id) {
        return repository.findById(id);
    }

    public List<Note> getAllNotes() {
        return repository.findAll();
    }

    public Note updateNote(UUID id, String title, String content) {
        Optional<Note> noteOpt = repository.findById(id);
        if (noteOpt.isPresent()) {
            Note note = noteOpt.get();
            note.setContent(content);
            return repository.save(note);
        }
        throw new ResourceNotFoundException("Note not found");
    }

    public void deleteNote(UUID id) {
        repository.deleteById(id);
    }
}
