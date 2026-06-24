package com.infynixtech.aichatbot.controller;

import com.infynixtech.aichatbot.model.ChatMessage;
import com.infynixtech.aichatbot.model.ChatResponse;
import com.infynixtech.aichatbot.model.FaqItem;
import com.infynixtech.aichatbot.service.ChatbotService;
import com.infynixtech.aichatbot.service.FaqService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * REST API controller exposing chat interaction endpoints.
 * Integrates asynchronous request routing for modern web client communication.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allows calls from distinct ports in development environments
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

    private final ChatbotService chatbotService;
    private final FaqService faqService;

    @Autowired
    public ChatController(ChatbotService chatbotService, FaqService faqService) {
        this.chatbotService = chatbotService;
        this.faqService = faqService;
    }

    /**
     * POST endpoint that accepts client messages and returns an asynchronous response.
     * Demonstrates Concurrency and Async HTTP processing.
     */
    @PostMapping("/chat")
    public CompletableFuture<ResponseEntity<ChatResponse>> processMessage(@RequestBody ChatMessage message) {
        logger.debug("Received HTTP POST message request from user: {}", message.getSender());
        
        return chatbotService.getResponseAsync(message)
                .thenApply(chatResponse -> {
                    logger.debug("Successfully resolved response payload for user.");
                    return ResponseEntity.ok(chatResponse);
                })
                .exceptionally(ex -> {
                    logger.error("Error occurred while processing message asynchronously", ex);
                    ChatResponse errorResponse = new ChatResponse(
                            "An internal error occurred while processing your request. Please try again.",
                            "ERROR",
                            0.0,
                            0
                    );
                    return ResponseEntity.internalServerError().body(errorResponse);
                });
    }

    /**
     * GET endpoint that returns all configured FAQ items for quick-reference elements in the GUI.
     */
    @GetMapping("/faqs")
    public ResponseEntity<List<FaqItem>> getAllFaqs() {
        logger.debug("Received HTTP GET request for full FAQ list.");
        return ResponseEntity.ok(faqService.getFaqList());
    }
}
