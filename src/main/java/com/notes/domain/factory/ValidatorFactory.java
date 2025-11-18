package com.notes.domain.factory;

import com.notes.domain.strategy.GrammarValidationStrategy;
import com.notes.domain.strategy.LanguageToolValidationStrategy;
import org.springframework.stereotype.Component;

@Component
public class ValidatorFactory {
    
    public GrammarValidationStrategy createValidator(String type) {
        return switch(type.toLowerCase()) {
            case "languagetool" -> new LanguageToolValidationStrategy();
            default -> throw new IllegalArgumentException("Validador desconocido: " + type);
        };
    }
    
    public GrammarValidationStrategy getDefaultValidator() {
        return createValidator("languagetool");
    }
}