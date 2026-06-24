package com.infynixtech.aichatbot.service.nlp.intent;

import com.infynixtech.aichatbot.service.nlp.Intent;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * Handles Fallback / Unrecognized Intents.
 * Demonstrates Inheritance (implements IntentProcessor).
 */
@Component
public class FallbackProcessor implements IntentProcessor {

    private final String[] fallbacks = {
        "I'm sorry, I didn't quite get that. Could you please rephrase your question?",
        "Hmm, I am not sure I understand. Try asking about our internships, services, or locations. You can type 'help' to see what I can do.",
        "I couldn't match your request to an FAQ. Can you try asking in a different way?",
        "I'm still learning! I don't know the answer to that yet. Feel free to contact our support team at support@infynixtech.com for further assistance."
    };

    private final Random random = new Random();

    @Override
    public Intent getIntent() {
        return Intent.FALLBACK;
    }

    @Override
    public String process(String userMessage) {
        int index = random.nextInt(fallbacks.length);
        return fallbacks[index];
    }
}
