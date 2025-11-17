package com.notes.presentation.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record NoteDTO (
    UUID id,
    String title,
    String content,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
