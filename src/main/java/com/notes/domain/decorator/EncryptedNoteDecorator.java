package com.notes.domain.decorator;

import com.notes.domain.model.Note;
import java.util.Base64;

public class EncryptedNoteDecorator extends NoteDecorator {
    
    private String encryptionKey;
    
    public EncryptedNoteDecorator(Note wrappedNote, String key) {
        super(wrappedNote);
        this.encryptionKey = key;
    }
    
    @Override
    public String getContent() {
        return encrypt(super.getContent());
    }
    
    private String encrypt(String content) {
        return "[ENCRIPTADO] " + 
               Base64.getEncoder().encodeToString(content.getBytes());
    }
    
    public String getDecryptedContent() {
        String encrypted = super.getContent();
        if (encrypted.startsWith("[ENCRIPTADO] ")) {
            String base64 = encrypted.replace("[ENCRIPTADO] ", "");
            byte[] decodedBytes = Base64.getDecoder().decode(base64);
            return new String(decodedBytes);
        }
        return encrypted;
    }
}
