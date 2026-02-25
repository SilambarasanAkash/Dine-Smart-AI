package com.dine_smart.ai.controller;

import com.dine_smart.ai.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping
    public ResponseEntity<String> chat( @RequestParam String query,
                                        @RequestParam String sessionId) {

        String response = chatService.chat(query,sessionId);

        return ResponseEntity.ok(response);
    }
}

