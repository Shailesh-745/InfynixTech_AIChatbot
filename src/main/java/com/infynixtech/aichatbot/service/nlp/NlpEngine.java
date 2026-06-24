package com.infynixtech.aichatbot.service.nlp;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Natural Language Processing (NLP) Engine.
 * Utilizes precompiled Regular Expressions and Rule-Based keyword matching for Intent Recognition.
 */
@Service
public class NlpEngine {

    private final Map<Intent, Pattern> intentPatterns = new HashMap<>();

    public NlpEngine() {
        initializePatterns();
    }

    /**
     * Set up matching rules for each Intent.
     */
    private void initializePatterns() {
        // Greetings: standard hellos, hey, yo, good morning, etc.
        intentPatterns.put(Intent.GREETING, Pattern.compile(
                ".*\\b(hello|hi|hey|greetings|morning|afternoon|evening|yo|hola|hey there|good morning|good afternoon|good evening|whats up|howdy)\\b.*",
                Pattern.CASE_INSENSITIVE
        ));

        // Help: guide, help, what can you do, etc.
        intentPatterns.put(Intent.HELP, Pattern.compile(
                ".*\\b(help|guide|manual|instructions|what\\s+can\\s+you\\s+do|features|how\\s+does\\s+it\\s+work|menu|commands|list)\\b.*",
                Pattern.CASE_INSENSITIVE
        ));

        // Chitchat: small talk, appreciation, identity, jokes, age, etc.
        intentPatterns.put(Intent.CHITCHAT, Pattern.compile(
                ".*\\b(how\\s+are\\s+you|hows\\s+it\\s+going|how's\\s+it\\s+going|thank|thanks|joke|funny|laugh|robot|bot|human|real|bye|goodbye|adios|see\\s+you|name|who\\s+are\\s+you|awesome|cool|perfect|great|ok|okay|well\\s+done)\\b.*",
                Pattern.CASE_INSENSITIVE
        ));

        // FAQ Queries: typically questions about AI, ML, NLP, tokenization, neural networks, etc.
        intentPatterns.put(Intent.FAQ, Pattern.compile(
                ".*\\b(what|where|how|why|who|when|can|is|does|are|do|difference|supervised|unsupervised|llm|turing|reinforcement|overfitting|classification|regression|tokenization|neural|intent|entities|training)\\b.*",
                Pattern.CASE_INSENSITIVE
        ));
    }

    /**
     * Intent classification result wrapper.
     * Demonstrates Encapsulation.
     */
    public static class IntentClassification {
        private final Intent intent;
        private final double confidence;

        public IntentClassification(Intent intent, double confidence) {
            this.intent = intent;
            this.confidence = confidence;
        }

        public Intent getIntent() {
            return intent;
        }

        public double getConfidence() {
            return confidence;
        }
    }

    /**
     * Analyzes input text and classifies the corresponding Intent.
     */
    public IntentClassification classify(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new IntentClassification(Intent.FALLBACK, 0.0);
        }

        String normalizedText = text.trim().toLowerCase();

        // 1. Check for Greeting Pattern
        if (intentPatterns.get(Intent.GREETING).matcher(normalizedText).matches()) {
            if (intentPatterns.get(Intent.CHITCHAT).matcher(normalizedText).matches()) {
                return new IntentClassification(Intent.CHITCHAT, 0.90);
            }
            return new IntentClassification(Intent.GREETING, 0.95);
        }

        // 2. Check for Chitchat Pattern (Direct)
        if (intentPatterns.get(Intent.CHITCHAT).matcher(normalizedText).matches()) {
            return new IntentClassification(Intent.CHITCHAT, 0.90);
        }

        // 3. Check for Help Pattern
        if (intentPatterns.get(Intent.HELP).matcher(normalizedText).matches()) {
            return new IntentClassification(Intent.HELP, 0.90);
        }

        // 4. Check for FAQ Indicators
        if (intentPatterns.get(Intent.FAQ).matcher(normalizedText).matches()) {
            return new IntentClassification(Intent.FAQ, 0.85);
        }

        // 5. Fallback if no matching patterns found
        return new IntentClassification(Intent.FALLBACK, 0.30);
    }
}
