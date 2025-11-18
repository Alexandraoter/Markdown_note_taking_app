package com.notes.domain.observer;

import com.notes.domain.model.Note;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class AuditObserver implements NoteObserver {
    
    @Override
    public void onNoteCreated(Note note) {
        logAudit("CREADA", note, LocalDateTime.now());
    }
    
    @Override
    public void onNoteUpdated(Note note) {
        logAudit("ACTUALIZADA", note, LocalDateTime.now());
    }
    
    @Override
    public void onNoteDeleted(Note note) {
        logAudit("ELIMINADA", note, LocalDateTime.now());
    }
    
    private void logAudit(String accion, Note note, LocalDateTime fecha) {
        System.out.println("📋 AUDIT LOG: Nota " + note.getId() + 
                          " fue " + accion + " a las " + fecha);
    }
}