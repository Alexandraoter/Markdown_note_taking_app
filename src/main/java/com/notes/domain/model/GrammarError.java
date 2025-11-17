package com.notes.domain.model;

public record GrammarError(
    int line,
    int column,
    String message,
    String type
) {}
