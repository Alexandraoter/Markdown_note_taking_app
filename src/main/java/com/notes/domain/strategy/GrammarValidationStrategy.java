package com.notes.domain.strategy;

import com.notes.domain.model.GrammarError;

import java.util.List;

public interface GrammarValidationStrategy {
    List<GrammarError> validate(String content);
}
