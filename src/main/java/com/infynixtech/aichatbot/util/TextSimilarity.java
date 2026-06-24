package com.infynixtech.aichatbot.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Text Similarity Utility Class.
 * Implements Jaccard Token Similarity and Levenshtein Distance.
 */
public class TextSimilarity {

    /**
     * Calculates the Jaccard similarity coefficient between two strings.
     * Jaccard similarity = (size of intersection of tokens) / (size of union of tokens).
     */
    public static double calculateJaccardSimilarity(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return 0.0;
        }
        
        Set<String> set1 = tokenizeAndNormalize(s1);
        Set<String> set2 = tokenizeAndNormalize(s2);

        if (set1.isEmpty() && set2.isEmpty()) {
            return 1.0;
        }
        if (set1.isEmpty() || set2.isEmpty()) {
            return 0.0;
        }

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        return (double) intersection.size() / union.size();
    }

    /**
     * Calculates Levenshtein Similarity.
     * Levenshtein Similarity = 1 - (Levenshtein Distance / max length of strings)
     */
    public static double calculateLevenshteinSimilarity(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return 0.0;
        }

        String n1 = s1.trim().toLowerCase();
        String n2 = s2.trim().toLowerCase();

        if (n1.equals(n2)) {
            return 1.0;
        }

        int maxLength = Math.max(n1.length(), n2.length());
        if (maxLength == 0) {
            return 1.0;
        }

        int distance = calculateLevenshteinDistance(n1, n2);
        return 1.0 - ((double) distance / maxLength);
    }

    /**
     * Computes the Levenshtein distance between two character sequences.
     */
    private static int calculateLevenshteinDistance(String s1, String s2) {
        int[] costs = new int[s2.length() + 1];
        for (int i = 0; i <= s1.length(); i++) {
            int lastValue = i;
            for (int j = 0; j <= s2.length(); j++) {
                if (i == 0) {
                    costs[j] = j;
                } else {
                    if (j > 0) {
                        int newValue = costs[j - 1];
                        if (s1.charAt(i - 1) != s2.charAt(j - 1)) {
                            newValue = Math.min(Math.min(newValue, lastValue), costs[j]) + 1;
                        }
                        costs[j - 1] = lastValue;
                        lastValue = newValue;
                    }
                }
            }
            if (i > 0) {
                costs[s2.length()] = lastValue;
            }
        }
        return costs[s2.length()];
    }

    /**
     * Tokenizes text, converts to lowercase, removes punctuation, and filters stop words.
     */
    private static Set<String> tokenizeAndNormalize(String text) {
        String cleaned = text.toLowerCase()
                .replaceAll("[^a-zA-Z0-9\\s]", " ")
                .replaceAll("\\s+", " ");
        
        String[] tokens = cleaned.split(" ");
        
        Set<String> stopWords = new HashSet<>(Arrays.asList(
                "is", "a", "an", "the", "are", "of", "in", "at", "for", "to", "on", "with", "and", "or", "your", "our", "do", "does", "you"
        ));

        return Arrays.stream(tokens)
                .map(String::trim)
                .filter(token -> !token.isEmpty() && !stopWords.contains(token))
                .collect(Collectors.toSet());
    }
}
