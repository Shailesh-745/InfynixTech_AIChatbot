package com.infynixtech.aichatbot.service.nlp.intent;

import com.infynixtech.aichatbot.service.nlp.Intent;
import org.springframework.stereotype.Component;

import java.util.Random;

/**
 * Polymorphic processor handling the CHITCHAT intent (small talk).
 * Demonstrates Strategy Pattern, Inheritance, and Encapsulation.
 */
@Component
public class ChitchatProcessor implements IntentProcessor {

    private final Random random = new Random();

    // Arrays of response variations to make the bot feel alive and dynamic
    private final String[] wellBeingResponses = {
        "I am functioning at peak performance on your Java server! How are you doing today?",
        "I'm doing great, thanks for asking! Ready to answer any questions you have about AI.",
        "System checks are green! I'm running smoothly and excited to help you."
    };

    private final String[] nameResponses = {
        "I am InfynixBot, an AI chatbot built with Java Spring Boot! How can I assist you?",
        "My name is InfynixBot. I was programmed using Java OOP design principles to discuss Artificial Intelligence."
    };

    private final String[] botNatureResponses = {
        "I am a software bot powered by rule-based NLP and text-similarity algorithms. No biological parts here, just clean Java code!",
        "I'm an AI assistant! While I don't have feelings, I do have a robust rule engine to keep our conversation going."
    };

    private final String[] appreciationResponses = {
        "You're very welcome! I'm happy to help.",
        "Glad I could be of assistance! Let me know if you have other questions.",
        "Anytime! I enjoy discussing AI topics.",
        "No problem! Let me know what else you want to explore."
    };

    private final String[] jokes = {
        "Why do programmers wear glasses? Because they don't C#! 🤓",
        "Why did the computer go to the doctor? Because it had a virus! 🦠",
        "There are 10 types of people in the world: those who understand binary, and those who don't. 💻",
        "What is an AI's favorite food? Microchips! 🍟",
        "Why did the neural network go to therapy? It had too many hidden layers! 🧠"
    };

    private final String[] farewellResponses = {
        "Goodbye! Have an awesome day ahead!",
        "Farewell! Feel free to open a chat session whenever you want to discuss AI again.",
        "Bye! Happy coding!"
    };

    @Override
    public Intent getIntent() {
        return Intent.CHITCHAT;
    }

    @Override
    public String process(String userMessage) {
        if (userMessage == null) {
            return getRandomResponse(appreciationResponses);
        }

        String normalized = userMessage.trim().toLowerCase();

        // 1. Check for well-being questions
        if (normalized.matches(".*\\b(how\\s+are\\s+you|hows\\s+it\\s+going|how's\\s+it\\s+going|are\\s+you\\s+ok|doing\\s+well)\\b.*")) {
            return getRandomResponse(wellBeingResponses);
        }

        // 2. Check for identity/name queries
        if (normalized.matches(".*\\b(what\\s+is\\s+your\\s+name|who\\s+are\\s+you|your\\s+name|call\\s+you)\\b.*")) {
            return getRandomResponse(nameResponses);
        }

        // 3. Check for bot nature questions
        if (normalized.matches(".*\\b(robot|bot|human|real|machine|artificial)\\b.*")) {
            return getRandomResponse(botNatureResponses);
        }

        // 4. Check for jokes
        if (normalized.matches(".*\\b(joke|jokes|funny|laugh|make\\s+me\\s+laugh)\\b.*")) {
            return getRandomResponse(jokes);
        }

        // 5. Check for farewells
        if (normalized.matches(".*\\b(bye|goodbye|adios|see\\s+you|talk\\s+to\\s+you\\s+later|exit)\\b.*")) {
            return getRandomResponse(farewellResponses);
        }

        // 6. Check for appreciation/acknowledgments
        if (normalized.matches(".*\\b(thank|thanks|awesome|cool|perfect|great|ok|okay|well\\s+done)\\b.*")) {
            return getRandomResponse(appreciationResponses);
        }

        // Default small talk response
        return "That's interesting! I love chatting, but I am particularly skilled at explaining AI, Machine Learning, and NLP. Ask me something like: 'What is Deep Learning?' or type 'help' for my full menu!";
    }

    private String getRandomResponse(String[] responseArray) {
        int index = random.nextInt(responseArray.length);
        return responseArray[index];
    }
}
