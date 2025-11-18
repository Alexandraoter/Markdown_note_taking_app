package com.notes;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.notes.application.service.NoteService;
import com.notes.domain.observer.AuditObserver;
import com.notes.domain.observer.NotificationObserver;

@SpringBootApplication
public class MarkdownNotesAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarkdownNotesAppApplication.class, args);
	}

	  @Bean
    public CommandLineRunner initializeObservers(
        NoteService noteService,
        NotificationObserver notificationObserver,
        AuditObserver auditObserver
    ) {
        return args -> {
            noteService.attachObserver(notificationObserver);
            noteService.attachObserver(auditObserver);
            System.out.println("✅ Observadores registrados");
        };
    }

}
