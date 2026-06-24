package com.infynixtech.aichatbot.model;

import java.util.List;

/**
 * Represents an FAQ entry.
 * Encapsulates the question, category, keywords, and corresponding answer.
 */
public class FaqItem {
    private int id;
    private String category;
    private String question;
    private String answer;
    private List<String> keywords;

    public FaqItem() {
    }

    public FaqItem(int id, String category, String question, String answer, List<String> keywords) {
        this.id = id;
        this.category = category;
        this.question = question;
        this.answer = answer;
        this.keywords = keywords;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }
}
