package com.notes.domain.factory;

import com.notes.domain.strategy.MarkdownRenderStrategy;
import com.notes.domain.strategy.FlexmarkRenderStrategy;



public class RendererFactory {
    
    public MarkdownRenderStrategy createRenderer(String type) {
        return switch(type.toLowerCase()) {
            case "flexmark" -> new FlexmarkRenderStrategy();
            case "commonmark" -> new FlexmarkRenderStrategy(); // Por ahora
            default -> throw new IllegalArgumentException("Renderizador desconocido: " + type);
        };
    }
    
    public MarkdownRenderStrategy getDefaultRenderer() {
        return createRenderer("flexmark");
    }
}