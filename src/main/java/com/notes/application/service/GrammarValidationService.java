package com.notes.application.service;

import com.notes.domain.strategy.GrammarValidationStrategy;
import org.springframework.stereotype.Service;
import java.util.List;
import com.notes.domain.model.GrammarError;





@Service
public class GrammarValidationService {
    private final GrammarValidationStrategy strategy;

    public GrammarValidationService(GrammarValidationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<GrammarError> validate(String content) {
    return strategy.validate(content);
    }
}
