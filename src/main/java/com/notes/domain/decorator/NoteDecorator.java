package com.notes.domain.decorator;

import com.notes.domain.model.Note;
import java.util.UUID;
import java.time.LocalDateTime;

public abstract class NoteDecorator extends Note {
    
    protected Note wrappedNote;
    
    public NoteDecorator(Note wrappedNote) {
        super(wrappedNote.getTitle(), wrappedNote.getContent());
        this.wrappedNote = wrappedNote;
    }
    
    @Override
    public UUID getId() {
        return wrappedNote.getId();
    }
    
    @Override
    public String getTitle() {
        return wrappedNote.getTitle();
    }
    
    @Override
    public String getContent() {
        return wrappedNote.getContent();
    }
    
    @Override
    public LocalDateTime getCreatedAt() {
        return wrappedNote.getCreatedAt();
    }
    
    @Override
    public LocalDateTime getUpdatedAt() {
        return wrappedNote.getUpdatedAt();
    }
}