package com.example.nyangtodac_domain.diary.infrastructure.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Embeddable
@Getter
public class Feedback {

    @Column(columnDefinition = "TEXT")
    private String feedback;

    protected Feedback() {
    }

    public Feedback(String feedback) {
        this.feedback = feedback;
    }
}
