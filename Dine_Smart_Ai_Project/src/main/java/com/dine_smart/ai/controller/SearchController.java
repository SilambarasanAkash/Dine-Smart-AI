package com.dine_smart.ai.controller;

import com.dine_smart.ai.service.EmbeddingService;
import com.dine_smart.ai.service.VectorSearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final EmbeddingService embeddingService;
    private final VectorSearchService vectorSearchService;

    public SearchController(EmbeddingService embeddingService,
                            VectorSearchService vectorSearchService) {
        this.embeddingService = embeddingService;
        this.vectorSearchService = vectorSearchService;
    }

    @GetMapping
    public List<String> search(@RequestParam String query) {

        double[] embedding =
                embeddingService.generateEmbedding(query);

        return vectorSearchService.findRelevantContent(embedding);
    }
}

