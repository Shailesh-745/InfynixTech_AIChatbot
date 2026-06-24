package com.infynixtech.aichatbot.service.nlp.intent;

import com.infynixtech.aichatbot.service.nlp.Intent;

/**
 * Interface representing a strategy for processing a specific intent.
 * Demonstrates the OOP principles of Polymorphism and Strategy Pattern.
 */
public interface IntentProcessor {
    
    /**
     * Gets the specific Intent that this processor handles.
     */
    Intent getIntent();

    /**
     * Generates a response message based on the user's input.
     */
    String process(String userMessage);
}
