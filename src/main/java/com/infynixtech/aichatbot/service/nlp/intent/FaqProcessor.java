package com.infynixtech.aichatbot.service.nlp.intent;

import com.infynixtech.aichatbot.service.nlp.Intent;
import com.infynixtech.aichatbot.service.FaqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Handles FAQ Intents.
 * Delegates the lookup to FaqService which uses similarity algorithms to locate the best matching FAQ.
 * Demonstrates Dependency Injection and Polymorphism.
 */
@Component
public class FaqProcessor implements IntentProcessor {

    private final FaqService faqService;

    @Autowired
    public FaqProcessor(FaqService faqService) {
        this.faqService = faqService;
    }

    @Override
    public Intent getIntent() {
        return Intent.FAQ;
    }

    @Override
    public String process(String userMessage) {
        return faqService.findAnswer(userMessage);
    }
}
