package com.vidsonet_backend.service.impl;

import com.vidsonet_backend.dto.chat.ChatRequest;
import com.vidsonet_backend.dto.chat.ChatResponse;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.FFmpegFrameRecorder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Service
public class ChatService {

    private static final Logger log = LoggerFactory.getLogger(ChatService.class);
    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    /**
     * Processes a chat request and returns the response.
     *
     * @param request the chat request containing the message
     * @return the response message
     */
    public ChatResponse chat(ChatRequest request) {
        Prompt prompt = new Prompt(request.message());
        String message = chatClient
                .prompt(prompt)
                .call()
                .content();
        return ChatResponse.builder()
                .message(message)
                .build();
    }


}