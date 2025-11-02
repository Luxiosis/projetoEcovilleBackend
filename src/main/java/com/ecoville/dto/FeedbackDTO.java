// src/main/java/com/ecoville/dto/FeedbackDTO.java
package com.ecoville.dto;

import lombok.Data;

@Data
public class FeedbackDTO {
    private String feedback;

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}