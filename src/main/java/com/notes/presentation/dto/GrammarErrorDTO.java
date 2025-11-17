package com.notes.presentation.dto;

public record GrammarErrorDTO(
    int line,
    int column,
    String message,
    String type
) {}
