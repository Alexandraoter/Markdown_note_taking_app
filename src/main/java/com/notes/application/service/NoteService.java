package com.notes.application.service;

import com.notes.domain.model.Note;
import com.notes.domain.observer.NoteObserver;
import com.notes.infrastructure.repository.NoteRepository;
import java.util.*;

// Spring debe inyectar esta clase, ya sea a través de @Service o un método @Bean en AppConfiguration
public class NoteService {
    
    private final NoteRepository repository;
    private final List<NoteObserver> observers;
    
    public NoteService(NoteRepository repository) {
        this.repository = repository;
        this.observers = new ArrayList<>();
    }
    
    // --- LÓGICA DE OBSERVADOR ---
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
    
    // --- MÉTODOS CRUD ---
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
    
    /**
     * CORREGIDO: Acepta Título y Contenido para coincidir con NoteController.
     */
    public Note updateNote(UUID id, String title, String content) {
        Optional<Note> noteOpt = repository.findById(id);
        if (noteOpt.isPresent()) {
            Note note = noteOpt.get();
            
            // Se asegura de actualizar ambos campos
            note.setTitle(title); 
            note.setContent(content);
            
            Note updated = repository.save(note);
            notifyObserversUpdated(updated);
            return updated;
        }
        // La prueba unitaria de fallo espera esta excepción
        throw new RuntimeException("Note not found"); 
    }
    
    /**
     * CORREGIDO: Llama a deleteById y lanza excepción si no se encuentra.
     */
    public void deleteNote(UUID id) {
        Optional<Note> noteOpt = repository.findById(id);
        if (noteOpt.isPresent()) {
            Note note = noteOpt.get();
            
            // CORREGIDO: Usar deleteById para que coincida con el Mockito.verify en el test
            repository.deleteById(id);
            
            notifyObserversDeleted(note);
        } else {
            // Se lanza excepción para que el test de fallo pase
            throw new RuntimeException("Note not found"); 
        }
    }
}