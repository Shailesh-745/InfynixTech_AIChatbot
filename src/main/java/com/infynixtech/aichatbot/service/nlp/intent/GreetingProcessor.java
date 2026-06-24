package com.infynixtech.aichatbot.service.nlp.intent;

import com.infynixtech.aichatbot.service.nlp.Intent;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * Handles Greeting Intents.
 * Demonstrates Inheritance (implements IntentProcessor).
 */
@Component
public class GreetingProcessor implements IntentProcessor {

    private final String[] greetings = {
        "Hello! I am InfynixBot, your virtual assistant. How can I help you today?",
        "Hi there! Welcome to InfynixTech. What can I do for you today?",
        "Greetings! I'm here to answer your questions about InfynixTech. How may I assist you?",
        "Hey! Good to see you. Feel free to ask me about our services, careers, or office hours."
    };

    private final Random random = new Random();

    @Override
    public Intent getIntent() {
        return Intent.GREETING;
    }

    @Override
    public String process(String userMessage) {
        int index = random.nextInt(greetings.length);
        return greetings[index];
    }
}
