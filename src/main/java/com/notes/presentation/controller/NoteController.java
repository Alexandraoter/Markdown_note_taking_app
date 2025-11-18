package com.notes.presentation.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.notes.presentation.dto.NoteDTO;
import com.notes.presentation.dto.NoteRequestDTO;
import com.notes.application.facade.NoteProcessingFacade;
import com.notes.application.service.NoteService;
import com.notes.presentation.dto.GrammarErrorDTO;
import com.notes.exceptions.ResourceNotFoundException;
import org.languagetool.rules.RuleMatch;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;



@RestController
@RequestMapping("api/notes")
@Tag(name = "Notes", description = "API para gestionar notas markdown")
public class NoteController {
    private final NoteProcessingFacade facade;
    private final NoteService noteService;
    private final com.notes.application.service.GrammarValidationService grammarValidationService;

    public NoteController(NoteProcessingFacade facade, NoteService noteService, com.notes.application.service.GrammarValidationService grammarValidationService) {
        this.facade = facade;
        this.noteService = noteService;
        this.grammarValidationService = grammarValidationService;
    }

    //crear nota
    @PostMapping
    @Operation(summary = "Crear nota", description = "Crea una nueva nota markdown")
    public NoteDTO createNote(@RequestBody NoteRequestDTO request) {
        var note = facade.processAndSaveNote(request.title(), request.content());
        return convertToDTO(note);
    }

    //obtener todas las notas
    @GetMapping
    @Operation(summary = "Listar notas", description = "Obtiene todas las notas")
    public List<NoteDTO> getAllNotes() {
        return noteService.getAllNotes().stream()
                .map(this::convertToDTO)
                .toList();
}

    //obtener nota por id
    @GetMapping("/{id}")
    @Operation(summary = "Obtener nota", description = "Obtiene una nota por su ID")
    public ResponseEntity<NoteDTO> getNoteById(@PathVariable UUID id) { 
        var note = noteService.getNoteById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Note with ID " + id + " not found")); 
        return ResponseEntity.ok(convertToDTO(note)); 
    }

    //renderizar nota a HTML
    @GetMapping("/{id}/render")
    @Operation(summary = "Renderizar nota", description = "Renderiza una nota markdown a HTML")
    public String renderNote(@PathVariable UUID id) {
        return facade.renderNote(id);
    }

    //actualizar nota
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar nota", description = "Actualiza una nota por su ID")
    public NoteDTO updateNote(@PathVariable UUID id, @RequestBody NoteRequestDTO request) {
        var note = noteService.updateNote(id, request.title(), request.content());
        return convertToDTO(note);
    }

    //eliminar nota
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar nota", description = "Elimina una nota por su ID")
    public void deleteNote(@PathVariable UUID id) {
        noteService.deleteNote(id);
    }

    //cargar archivo markdown
    @PostMapping("/upload")
    @Operation(summary = "Cargar archivo markdown", description = "Carga un archivo markdown y crea una nota")
    public NoteDTO uploadMarkdown(@RequestParam("file") MultipartFile file) throws IOException{
        String content = new String(file.getBytes(), StandardCharsets.UTF_8);
        var note = facade.processAndSaveNote(file.getOriginalFilename(), content);
        return convertToDTO(note);
    }


    //verificar gramatica de una nota
    @PostMapping("/{id}/check-grammar")
    @Operation(summary = "Verificar gramática de una nota", description = "Verifica la gramática de una nota por su ID")
    public List<GrammarErrorDTO> checkGrammar(@PathVariable UUID id) {
        var note = noteService.getNoteById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nota no encontrada"));
        
        var errors = grammarValidationService.validate(note.getContent());
        return errors.stream()
                .map(e -> new GrammarErrorDTO(
                        e.line(),
                        e.column(),
                        e.message(),
                        e.type()


                ))
                .toList();
    }

    //verificar gramatica de un texto directo
    @PostMapping("/check-grammar-text")
    @Operation(summary = "Verificar gramática de un texto", description = "Verifica la gramática de un texto proporcionado")
    public List<GrammarErrorDTO> checkGrammarText(@RequestBody String content) {
        var errors = grammarValidationService.validate(content);
        return errors.stream()
                .map(e -> new GrammarErrorDTO(
                        e.line(),
                        e.column(),
                        e.message(),
                        e.type()


                ))
                .toList();
    }


    //metodo auxiliar para convertir Note a NoteDTO
    private NoteDTO convertToDTO(com.notes.domain.model.Note note) {
        return new NoteDTO(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }
}   
