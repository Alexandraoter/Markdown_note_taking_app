package com.notes.domain.decorator;

import com.notes.domain.model.Note;
import java.util.HashSet;
import java.util.Set;

public class TaggedNoteDecorator extends NoteDecorator {
    
    private Set<String> tags;
    
    public TaggedNoteDecorator(Note wrappedNote) {
        super(wrappedNote);
        this.tags = new HashSet<>();
    }
    
    public void addTag(String tag) {
        tags.add(tag);
    }
    
    public void removeTag(String tag) {
        tags.remove(tag);
    }
    
    public Set<String> getTags() {
        return new HashSet<>(tags);
    }
    
    public boolean hasTag(String tag) {
        return tags.contains(tag);
    }
    
    public String getTagsAsString() {
        return String.join(", ", tags);
    }
}