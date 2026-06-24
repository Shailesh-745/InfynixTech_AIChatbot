package com.infynixtech.aichatbot.service.nlp.intent;

import com.infynixtech.aichatbot.service.nlp.Intent;
import org.springframework.stereotype.Component;

/**
 * Handles Help Intents.
 * Demonstrates Inheritance (implements IntentProcessor).
 */
@Component
public class HelpProcessor implements IntentProcessor {

    @Override
    public Intent getIntent() {
        return Intent.HELP;
    }

    @Override
    public String process(String userMessage) {
        return "Here are the AI topics I can help you with:<br>" +
               "• <b>Artificial Intelligence & LLMs:</b> Definitions, Turing test, Large Language Models.<br>" +
               "• <b>Machine & Deep Learning:</b> Supervised vs. Unsupervised, Neural Networks, Overfitting.<br>" +
               "• <b>NLP & Tokenization:</b> Tokenization details, Language Processing algorithms.<br>" +
               "• <b>Chatbot Architectures:</b> Intents and Entities, Chatbot mechanisms.<br><br>" +
               "Simply type your question in the chat bar below, select a suggested FAQ, or just start chatting with me!";
    }
}
