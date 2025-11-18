package com.notes.application;

import com.notes.application.service.NoteService;
import com.notes.domain.model.Note;
import com.notes.infrastructure.repository.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class NoteServiceTest {
    @Mock
    private NoteRepository repository;

    @InjectMocks
    private NoteService noteService;

    private Note testNote;
    private UUID testId;

    @BeforeEach
    void setUp() {
        testId = UUID.randomUUID();
        testNote = new Note("Test Title", "Test Content");
    }

    @Test
    void testCreateNote() {
        when(repository.save(any(Note.class))).thenReturn(testNote);

        Note result = noteService.createNote("Test Title", "Test Content");

        assertNotNull(result);
        assertEquals("Test Title", result.getTitle());
        assertEquals("Test Content", result.getContent());
        verify(repository, times(1)).save(any(Note.class));
    }

    @Test
    void testGetNoteById() {
        when(repository.findById(testId)).thenReturn(Optional.of(testNote));

        Optional<Note> result = noteService.getNoteById(testId);

        assertTrue(result.isPresent());
        assertEquals("Test Title", result.get().getTitle());
    }    
    @Test
    public void testUpdateNote() {
        UUID randomId = UUID.randomUUID();
        when(repository.findById(testId)).thenReturn(Optional.of(testNote));
        when(repository.save(any(Note.class))).thenReturn(testNote);

        // call the existing updateNote(UUID, String) method to update content
        noteService.updateNote(testId, "Update Content");

        assertEquals("Update Content", testNote.getContent());
        verify(repository, times(1)).save(any(Note.class));
    }

    @Test
    public void testDeleteNote() {
        noteService.deleteNote(testId);
        verify(repository, times(1)).deleteById(testId);
    }
}