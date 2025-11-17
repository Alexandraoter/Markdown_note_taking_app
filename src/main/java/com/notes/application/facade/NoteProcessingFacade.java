package com.notes.application.facade;

import com.notes.domain.model.Note;
import com.notes.domain.strategy.MarkdownRenderStrategy;
import com.notes.application.service.NoteService;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class NoteProcessingFacade {
    private final NoteService noteService;
    private final MarkdownRenderStrategy renderStrategy;

    public NoteProcessingFacade(NoteService noteService, MarkdownRenderStrategy renderStrategy) {
        this.noteService = noteService;
        this.renderStrategy = renderStrategy;
    }

    public Note processAndSaveNote(String title, String markdown) {
        String html = renderStrategy.render(markdown);
        return noteService.createNote(title, markdown);
    }

    public String renderNote(UUID noteId) {
        Note note = noteService.getNoteById(noteId)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        return renderStrategy.render(note.getContent());
        
    }
}
