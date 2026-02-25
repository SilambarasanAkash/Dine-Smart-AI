package com.dine_smart.ai.memory;

import java.util.ArrayList;
import java.util.List;

public class ChatSession {

    private List<String> messages = new ArrayList<>();

    public void addMessage(String role, String content) {
        messages.add(role + ": " + content);
    }

    public String getConversation() {
        return String.join("\n", messages);
    }

    public int size() {
        return messages.size();
    }

    public void removeOldest() {
        if (!messages.isEmpty()) {
            messages.remove(0);
        }
    }
}
