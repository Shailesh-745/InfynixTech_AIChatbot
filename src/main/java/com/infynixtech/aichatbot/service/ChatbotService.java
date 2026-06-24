package com.infynixtech.aichatbot.service;

import com.infynixtech.aichatbot.model.ChatMessage;
import com.infynixtech.aichatbot.model.ChatResponse;
import com.infynixtech.aichatbot.service.nlp.Intent;
import com.infynixtech.aichatbot.service.nlp.NlpEngine;
import com.infynixtech.aichatbot.service.nlp.intent.IntentProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Orchestrator Service for the Chatbot operations.
 * Handles async task assignment, routing inputs to respective processors, and timing responses.
 */
@Service
public class ChatbotService {

    private static final Logger logger = LoggerFactory.getLogger(ChatbotService.class);

    private final NlpEngine nlpEngine;
    private final List<IntentProcessor> processors;
    private final Map<Intent, IntentProcessor> processorMap = new HashMap<>();

    @Autowired
    public ChatbotService(NlpEngine nlpEngine, List<IntentProcessor> processors) {
        this.nlpEngine = nlpEngine;
        this.processors = processors;
    }

    /**
     * Map each polymorphic processor to its respective Intent enum for direct routing.
     */
    @PostConstruct
    public void init() {
        for (IntentProcessor processor : processors) {
            processorMap.put(processor.getIntent(), processor);
        }
        logger.info("ChatbotService initialized with {} intent processors.", processorMap.size());
    }

    /**
     * Processes the incoming message asynchronously on a background worker thread.
     * Demonstrates Multithreading/Concurrency and Polymorphism.
     */
    @Async("chatbotTaskExecutor")
    public CompletableFuture<ChatResponse> getResponseAsync(ChatMessage chatMessage) {
        long startTime = System.currentTimeMillis();
        String userText = chatMessage.getMessage();
        String currentThreadName = Thread.currentThread().getName();
        
        logger.debug("Processing message: '{}' on Thread: {}", userText, currentThreadName);

        // 1. Classify intent via NLP Engine
        NlpEngine.IntentClassification classification = nlpEngine.classify(userText);
        Intent intent = classification.getIntent();
        double confidence = classification.getConfidence();

        // 2. Select matching IntentProcessor (Polymorphism)
        IntentProcessor processor = processorMap.get(intent);
        if (processor == null) {
            processor = processorMap.get(Intent.FALLBACK);
            intent = Intent.FALLBACK;
            confidence = 0.0;
        }

        // 3. Process the intent to generate a response
        String responseText = processor.process(userText);

        // 4. Double check FAQ fallback (if FAQ search returned no matching item)
        if (intent == Intent.FAQ && "NO_MATCH".equals(responseText)) {
            logger.debug("FAQ processor returned NO_MATCH. Re-routing to FallbackProcessor.");
            IntentProcessor fallbackProcessor = processorMap.get(Intent.FALLBACK);
            responseText = fallbackProcessor.process(userText);
            intent = Intent.FALLBACK;
            confidence = 0.15; // Low confidence since it fell back
        }

        // 5. Simulate an artificial cognitive processing latency (e.g. 900-1100ms)
        // This is done to clearly demonstrate the multithreaded and non-blocking GUI design
        try {
            long minDelay = 800;
            long maxDelay = 1200;
            long randomDelay = minDelay + (long) (Math.random() * (maxDelay - minDelay));
            Thread.sleep(randomDelay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Async chat thread interrupted", e);
        }

        long responseTimeMs = System.currentTimeMillis() - startTime;
        logger.debug("Finished processing query on Thread {}. Elapsed: {}ms", currentThreadName, responseTimeMs);

        ChatResponse response = new ChatResponse(responseText, intent.name(), confidence, responseTimeMs);
        return CompletableFuture.completedFuture(response);
    }
}
