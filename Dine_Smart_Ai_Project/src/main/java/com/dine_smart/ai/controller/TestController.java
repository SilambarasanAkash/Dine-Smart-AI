package com.dine_smart.ai.controller;

import com.dine_smart.ai.service.EmbeddingService;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    private final EmbeddingService embeddingService;

    public TestController(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    @GetMapping("/embed")
    public String testEmbedding() {

        double[] embedding =
                embeddingService.generateEmbedding(
                        "Masala dosa is a veg breakfast item costing 80 rupees"
                );

        return "Embedding length: " + embedding.length;
    }
}

