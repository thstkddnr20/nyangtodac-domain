package com.example.nyangtodac_domain.diary.controller.diary;

import com.example.nyangtodac_domain.diary.domain.EmotionEnum;
import lombok.Getter;

@Getter
public class DiaryRequest {

    private EmotionEnum emotion;
    private String content;

    public DiaryRequest(EmotionEnum emotion, String content) {
        this.emotion = emotion;
        this.content = content;
    }
}
