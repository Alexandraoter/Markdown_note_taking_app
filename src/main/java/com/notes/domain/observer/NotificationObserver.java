package com.notes.domain.observer;

import com.notes.domain.model.Note;
import org.springframework.stereotype.Component;

@Component
public class NotificationObserver implements NoteObserver {
    
    @Override
    public void onNoteCreated(Note note) {
        System.out.println("📬 NOTIFICACIÓN: Nueva nota creada - " + note.getTitle());
    }
    
    @Override
    public void onNoteUpdated(Note note) {
        System.out.println("📬 NOTIFICACIÓN: Nota actualizada - " + note.getTitle());
    }
    
    @Override
    public void onNoteDeleted(Note note) {
        System.out.println("📬 NOTIFICACIÓN: Nota eliminada - " + note.getTitle());
    }
}