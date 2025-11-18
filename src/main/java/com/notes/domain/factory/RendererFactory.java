package com.notes.domain.factory;

import com.notes.domain.strategy.MarkdownRenderStrategy;
import com.notes.domain.strategy.FlexmarkRenderStrategy;
import org.springframework.stereotype.Component;

@Component
public class RendererFactory {
    
    public MarkdownRenderStrategy createRenderer(String type) {
        return switch(type.toLowerCase()) {
            case "flexmark" -> new FlexmarkRenderStrategy();
            default -> throw new IllegalArgumentException("Renderizador desconocido: " + type);
        };
    }
    
    public MarkdownRenderStrategy getDefaultRenderer() {
        return createRenderer("flexmark");
    }
}