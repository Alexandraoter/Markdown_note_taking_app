package com.notes.domain.observer;

import com.notes.domain.model.Note;

public interface NoteObserver {
    void onNoteCreated(Note note);
    void onNoteUpdated(Note note);
    void onNoteDeleted(Note note);
}