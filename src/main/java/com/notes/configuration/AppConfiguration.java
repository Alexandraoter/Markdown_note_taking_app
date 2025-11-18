package com.notes.configuration;

import com.notes.domain.factory.RendererFactory;
import com.notes.domain.factory.ValidatorFactory;
import com.notes.domain.observer.NotificationObserver;
import com.notes.domain.observer.AuditObserver;
import com.notes.domain.strategy.MarkdownRenderStrategy;
import com.notes.domain.strategy.GrammarValidationStrategy;
import com.notes.application.service.NoteService;
import com.notes.infrastructure.repository.NoteRepository; 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {
    

    @Bean
    public RendererFactory rendererFactory() {
        return new RendererFactory();
    }
    
    @Bean
    public ValidatorFactory validatorFactory() {
        return new ValidatorFactory();
    }
    

    @Bean
    public MarkdownRenderStrategy markdownRenderStrategy(RendererFactory factory) {

        return factory.getDefaultRenderer();
    }
    
    @Bean
    public GrammarValidationStrategy grammarValidationStrategy(ValidatorFactory factory) {
 
        return factory.getDefaultValidator();
    }
    

    @Bean
    public NotificationObserver notificationObserver() {
        return new NotificationObserver();
    }
    
    @Bean
    public AuditObserver auditObserver() {
        return new AuditObserver();
    }
    


    @Bean
    public NoteService noteService(
        NoteRepository repository, 
        NotificationObserver notificationObserver, 
        AuditObserver auditObserver 
    ) {

        NoteService service = new NoteService(repository);
        
        // CONEXIÓN DEL PATRÓN OBSERVER
        service.attachObserver(notificationObserver);
        service.attachObserver(auditObserver);
        
        return service;
    }
}