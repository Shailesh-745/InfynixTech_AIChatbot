package com.infynixtech.aichatbot.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.infynixtech.aichatbot.model.FaqItem;
import com.infynixtech.aichatbot.util.TextSimilarity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * FAQ Service that manages loading FAQ items from an external JSON file
 * and searches for the most relevant answer using matching algorithms.
 */
@Service
public class FaqService {

    private static final Logger logger = LoggerFactory.getLogger(FaqService.class);
    private List<FaqItem> faqList = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Loads the FAQ list from the classpath resource faqs.json.
     * Runs automatically after the service bean has been initialized.
     */
    @PostConstruct
    public void init() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("faqs.json")) {
            if (inputStream == null) {
                logger.error("Could not find faqs.json in resources directory.");
                return;
            }
            faqList = objectMapper.readValue(inputStream, new TypeReference<List<FaqItem>>() {});
            logger.info("Successfully loaded {} FAQs from JSON.", faqList.size());
        } catch (Exception e) {
            logger.error("Failed to load or parse faqs.json", e);
        }
    }

    /**
     * Finds the best matching FAQ answer for the user's query.
     */
    public String findAnswer(String userMessage) {
        if (userMessage == null || userMessage.trim().isEmpty() || faqList.isEmpty()) {
            return getFallbackMessage();
        }

        String normalizedQuery = userMessage.trim().toLowerCase();
        FaqItem bestMatch = null;
        double highestScore = 0.0;

        for (FaqItem faq : faqList) {
            double score = calculateMatchScore(normalizedQuery, faq);
            if (score > highestScore) {
                highestScore = score;
                bestMatch = faq;
            }
        }

        // Set a reasonable confidence threshold (e.g. 0.35)
        double confidenceThreshold = 0.35;
        if (bestMatch != null && highestScore >= confidenceThreshold) {
            logger.debug("Found FAQ match with score {}: '{}'", highestScore, bestMatch.getQuestion());
            return bestMatch.getAnswer();
        }

        logger.debug("No suitable FAQ match found. Best score was {}", highestScore);
        return getFallbackMessage();
    }

    /**
     * Computes a match score (0.0 to 1.0) between the user query and an FAQ item.
     */
    private double calculateMatchScore(String query, FaqItem faq) {
        String faqQuestionNormalized = faq.getQuestion().toLowerCase();
        
        // 1. Direct contains check (exact or substring match)
        if (faqQuestionNormalized.contains(query) || query.contains(faqQuestionNormalized)) {
            return 1.0;
        }

        // 2. Compute Levenshtein similarity on the question text
        double questionSimilarity = TextSimilarity.calculateLevenshteinSimilarity(query, faqQuestionNormalized);
        if (questionSimilarity >= 0.85) {
            return questionSimilarity;
        }

        // 3. Compute Jaccard similarity (word token intersection)
        double jaccardSimilarity = TextSimilarity.calculateJaccardSimilarity(query, faqQuestionNormalized);

        // 4. Keyword overlapping match
        double keywordScore = 0.0;
        int matchedKeywords = 0;
        for (String keyword : faq.getKeywords()) {
            String normalizedKeyword = keyword.toLowerCase();
            if (query.contains(normalizedKeyword)) {
                matchedKeywords++;
            }
        }
        if (!faq.getKeywords().isEmpty()) {
            keywordScore = (double) matchedKeywords / faq.getKeywords().size();
        }

        // Combine scores: weigh Jaccard similarity and Keyword match
        // Question similarity is a direct match, while others are backup indicators
        return Math.max(jaccardSimilarity, keywordScore * 0.8);
    }

    private String getFallbackMessage() {
        return "NO_MATCH";
    }

    /**
     * Gets the full list of FAQs.
     */
    public List<FaqItem> getFaqList() {
        return faqList;
    }
}
