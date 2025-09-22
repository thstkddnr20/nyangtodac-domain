package com.example.nyangtodac_domain.diary.infrastructure.jpa;

import com.example.nyangtodac_domain.common.infrastructure.jpa.BaseEntity;
import com.example.nyangtodac_domain.user.infrastructure.jpa.UserEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Getter
@Table(name = "diary")
public class DiaryEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity author;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EmotionEnum emotion;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Embedded
    private Feedback feedback;

    protected DiaryEntity() {
    }

    public DiaryEntity(UserEntity author, EmotionEnum emotion, String content) {
        this.author = author;
        this.emotion = emotion;
        this.content = content;
    }

    public void addFeedback(String comment) {
        this.feedback = new Feedback(comment);
    }
}
