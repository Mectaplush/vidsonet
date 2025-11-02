package com.vidsonet_backend.controller;


import com.vidsonet_backend.dto.chat.ChatRequest;
import com.vidsonet_backend.dto.chat.ChatResponse;
import com.vidsonet_backend.service.impl.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/ai")
public class AiChatController {
    private final ChatService chatService;
    public AiChatController(ChatService chatService) {
        this.chatService = chatService;
    }
    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return chatService.chat(request);
    }
}
