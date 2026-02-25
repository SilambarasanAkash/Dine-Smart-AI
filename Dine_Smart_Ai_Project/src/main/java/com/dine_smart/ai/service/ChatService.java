package com.dine_smart.ai.service;

import com.dine_smart.ai.memory.ChatSession;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private final EmbeddingService embeddingService;
    private final VectorSearchService vectorSearchService;
    private final OllamaService ollamaService;

    private Map<String, ChatSession> sessionStore = new HashMap<>();


    public ChatService(EmbeddingService embeddingService,
                       VectorSearchService vectorSearchService,
                       OllamaService ollamaService) {
        this.embeddingService = embeddingService;
        this.vectorSearchService = vectorSearchService;
        this.ollamaService = ollamaService;
    }

    public String chat(String query, String sessionId) {

        // 1️⃣ Get or create session
        sessionStore.putIfAbsent(sessionId, new ChatSession());
        ChatSession session = sessionStore.get(sessionId);

        // 2️⃣ Add user message to memory
        session.addMessage("User", query);

        // 3️⃣ Limit memory (keep last 10 messages)
        if (session.size() > 10) {
            session.removeOldest();
        }

        // 4️⃣ Generate embedding for current query
        double[] embedding = embeddingService.generateEmbedding(query);

        // 5️⃣ Retrieve relevant RAG context
        List<String> contextList =
                vectorSearchService.findRelevantContent(embedding);

        if (contextList.isEmpty()) {
            return "I can only answer questions related to our restaurant.";
        }

        String combinedContext = String.join("\n", contextList);

        // 6️⃣ Build FINAL prompt (Memory + RAG)
        String finalPrompt = """
            You are a helpful restaurant assistant.

            Use the provided context to answer.
            If question is unrelated, say you can only answer restaurant questions.

            Context:
            %s

            Conversation so far:
            %s

            Answer naturally.
            """.formatted(
                combinedContext,
                session.getConversation()
        );

        // 7️⃣ Call LLM
        String response = ollamaService.generateResponse(finalPrompt);

        // 8️⃣ Save assistant response in memory
        session.addMessage("Assistant", response);

        return response;
    }

}

