package com.competition.platform.submission.dto;

public class SubmissionResponse {
    private boolean isCorrect;
    private String feedback; // e.g., "Correct!" or "Incorrect, the right answer was..."

    public SubmissionResponse(boolean isCorrect, String feedback) {
        this.isCorrect = isCorrect;
        this.feedback = feedback;
    }

    // Getters and Setters
    public boolean isCorrect() {
        return isCorrect;
    }
    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }
    public String getFeedback() {
        return feedback;
    }
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}