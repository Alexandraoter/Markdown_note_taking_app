package com.notes.domain.strategy;

import org.languagetool.JLanguageTool;
import org.languagetool.language.AmericanEnglish;
import org.languagetool.rules.RuleMatch;

import com.notes.domain.model.GrammarError;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component; 

public class LanguageToolValidationStrategy implements GrammarValidationStrategy { 

    private JLanguageTool languageTool;

    public LanguageToolValidationStrategy() {
        try{
            this.languageTool = new JLanguageTool(new AmericanEnglish());
        } catch (Exception e) {
            throw new RuntimeException("Error initializing LanguageTool", e);
        }
    }

    @Override
    public List<GrammarError> validate(String content) {
        List<GrammarError> errors = new ArrayList<>();
        try {
            var matches = languageTool.check(content);
            for (var match : matches) {
                errors.add(new GrammarError(
                    0,
                    match.getFromPos(),
                    match.getMessage(),
                    match.getRule().getId()
                ));
            }
        } catch (Exception e) {
            System.err.println("Error during grammar validation: " + e.getMessage());
        }
        return errors;
    }
}