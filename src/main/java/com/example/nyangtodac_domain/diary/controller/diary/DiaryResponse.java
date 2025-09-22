package com.example.nyangtodac_domain.diary.controller.diary;

import com.example.nyangtodac_domain.diary.domain.Diary;
import com.example.nyangtodac_domain.diary.domain.EmotionEnum;
import com.example.nyangtodac_domain.diary.domain.Feedback;
import java.time.LocalDateTime;
import lombok.Getter;

@Getter
public class DiaryResponse {

    private EmotionEnum emotion;
    private String content;
    private Feedback feedback;
    private LocalDateTime createdAt;

    public DiaryResponse(Diary diary) {
        this.emotion = diary.getEmotion();
        this.content = diary.getContent();
        this.feedback = diary.getFeedback();
        this.createdAt = diary.getCreatedAt();
    }
}
