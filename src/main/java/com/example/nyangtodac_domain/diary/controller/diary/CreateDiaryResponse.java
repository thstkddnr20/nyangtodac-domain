package com.example.nyangtodac_domain.diary.controller.diary;

import com.example.nyangtodac_domain.diary.domain.Diary;
import com.example.nyangtodac_domain.diary.domain.EmotionEnum;
import lombok.Getter;

@Getter
public class CreateDiaryResponse {

    private Long id;
    private EmotionEnum emotion;
    private String content;

    public CreateDiaryResponse(Diary diary) {
        this.id = diary.getId();
        this.emotion = diary.getEmotion();
        this.content = diary.getContent();
    }
}
