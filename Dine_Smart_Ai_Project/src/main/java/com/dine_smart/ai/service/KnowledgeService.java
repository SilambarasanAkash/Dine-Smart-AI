package com.dine_smart.ai.service;

import com.dine_smart.ai.repository.KnowledgeRepository;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeService {

    private final EmbeddingService embeddingService;
    private final KnowledgeRepository knowledgeRepository;

    public KnowledgeService(EmbeddingService embeddingService,
                            KnowledgeRepository knowledgeRepository) {
        this.embeddingService = embeddingService;
        this.knowledgeRepository = knowledgeRepository;
    }

    public void addKnowledge(String title,
                             String category,
                             String itemType,
                             Double price,
                             String content,
                             String available) {

        double[] embeddingArray =
                embeddingService.generateEmbedding(content);

        String vectorString = convertToVectorString(embeddingArray);

        knowledgeRepository.insertKnowledge(
                title,
                category,
                itemType,
                price,
                content,
                vectorString,
                available
        );
    }

    private String convertToVectorString(double[] vector) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < vector.length; i++) {
            sb.append(vector[i]);
            if (i != vector.length - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
