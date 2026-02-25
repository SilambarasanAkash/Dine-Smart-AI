package com.dine_smart.ai.service;

import com.dine_smart.ai.repository.KnowledgeRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VectorSearchService {

    private final KnowledgeRepository repository;

    public VectorSearchService(KnowledgeRepository repository) {
        this.repository = repository;
    }

    public List<String> findRelevantContent(double[] queryEmbedding) {

        String vectorString = convertToVectorString(queryEmbedding);

        List<Object[]> results =
                repository.searchSimilar(vectorString);

        List<String> relevantContents = new ArrayList<>();

        for (Object[] row : results) {

            String content = (String) row[5];   // content column
            Double similarity = ((Number) row[6]).doubleValue();

            if (similarity >= 0.30 && similarity <=0.65) {
                relevantContents.add(content);
            }

        }

        return relevantContents;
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

