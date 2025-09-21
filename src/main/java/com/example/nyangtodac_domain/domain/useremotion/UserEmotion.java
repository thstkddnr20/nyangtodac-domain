package com.example.nyangtodac_domain.domain.useremotion;

import com.example.nyangtodac_domain.domain.user.User;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_emotion")
public class UserEmotion {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Embedded
    private EmotionScore emotionScore;

    protected UserEmotion() {
    }

    public UserEmotion(User user, EmotionScore emotionScore) {
        this.user = user;
        this.emotionScore = emotionScore;
    }

}
