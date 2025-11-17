package com.notes.domain.strategy;

import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.data.MutableDataSet;


public class FlexmarkRenderStrategy implements MarkdownRenderStrategy {
    private final Parser parser;
    private final HtmlRenderer renderer;

    public FlexmarkRenderStrategy() {
        MutableDataSet options = new MutableDataSet();
        this.parser = Parser.builder(options).build();
        this.renderer = HtmlRenderer.builder(options).build();
    }

    @Override
    public String render(String markdown) {
        if(markdown == null || markdown.isEmpty()) {
            return "";
        }
        var document = parser.parse(markdown);
        return renderer.render(document);
    }
}