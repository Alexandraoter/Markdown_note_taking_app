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
    public void testUpdateNote_success() {

        when(repository.findById(testId)).thenReturn(Optional.of(testNote));
        when(repository.save(any(Note.class))).thenReturn(testNote);
        
        String newTitle = "Updated Title";
        String newContent = "Updated Content";

        noteService.updateNote(testId, newTitle, newContent);

 
        assertEquals(newTitle, testNote.getTitle(), "El título debe ser actualizado.");
        assertEquals(newContent, testNote.getContent(), "El contenido debe ser actualizado.");
        verify(repository, times(1)).save(any(Note.class));
    }

   
    @Test
    public void testDeleteNote_success() {
      
        when(repository.findById(testId)).thenReturn(Optional.of(testNote));

        noteService.deleteNote(testId);
        
     
        verify(repository, times(1)).findById(testId);
        verify(repository, times(1)).deleteById(testId); // Tu servicio utiliza deleteById
    }


    @Test
    public void testDeleteNote_notFoundThrowsException() {
        UUID nonExistentId = UUID.randomUUID();
 
        when(repository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            noteService.deleteNote(nonExistentId);
        });
        

        verify(repository, never()).deleteById(any());
    }
}