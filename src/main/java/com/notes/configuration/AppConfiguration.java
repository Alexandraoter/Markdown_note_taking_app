package com.notes.configuration;


import com.notes.domain.strategy.FlexmarkRenderStrategy;
import com.notes.domain.strategy.MarkdownRenderStrategy;
import com.notes.domain.strategy.LanguageToolValidationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {
	
    @Bean
    public MarkdownRenderStrategy markdownRenderStrategy() {
        return new FlexmarkRenderStrategy();
    }

    @Bean
    public LanguageToolValidationStrategy grammarValidationStrategy() {
        return new LanguageToolValidationStrategy();
    }
}