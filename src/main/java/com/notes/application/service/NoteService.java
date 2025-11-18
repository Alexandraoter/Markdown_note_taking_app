package com.notes.application.service;

import com.notes.domain.model.Note;
import com.notes.domain.observer.NoteObserver;
import com.notes.infrastructure.repository.NoteRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class NoteService {
    
    private final NoteRepository repository;
    private final List<NoteObserver> observers;
    
    public NoteService(NoteRepository repository) {
        this.repository = repository;
        this.observers = new ArrayList<>();
    }
    
    // ← AGREGAR OBSERVADORES
    public void attachObserver(NoteObserver observer) {
        observers.add(observer);
    }
    
    public void detachObserver(NoteObserver observer) {
        observers.remove(observer);
    }
    
    private void notifyObserversCreated(Note note) {
        observers.forEach(o -> o.onNoteCreated(note));
    }
    
    private void notifyObserversUpdated(Note note) {
        observers.forEach(o -> o.onNoteUpdated(note));
    }
    
    private void notifyObserversDeleted(Note note) {
        observers.forEach(o -> o.onNoteDeleted(note));
    }
    
    // ← USAR OBSERVADORES EN OPERACIONES
    public Note createNote(String title, String content) {
        Note note = new Note(title, content);
        Note saved = repository.save(note);
        notifyObserversCreated(saved);  
        return saved;
    }
    
    public Optional<Note> getNoteById(UUID id) {
        return repository.findById(id);
    }
    
    public List<Note> getAllNotes() {
        return repository.findAll();
    }
    
    public Note updateNote(UUID id, String content) {
        Optional<Note> noteOpt = repository.findById(id);
        if (noteOpt.isPresent()) {
            Note note = noteOpt.get();
            note.setContent(content);
            Note updated = repository.save(note);
            notifyObserversUpdated(updated);  
            return updated;
        }
        throw new RuntimeException("Note not found");
    }
    
    public void deleteNote(UUID id) {
        Optional<Note> noteOpt = repository.findById(id);
        if (noteOpt.isPresent()) {
            Note note = noteOpt.get();
            repository.deleteById(id);
            notifyObserversDeleted(note);  
        }
    }
}