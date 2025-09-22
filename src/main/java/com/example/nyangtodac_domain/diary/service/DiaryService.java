package com.example.nyangtodac_domain.diary.service;

import com.example.nyangtodac_domain.diary.controller.diary.CreateDiaryResponse;
import com.example.nyangtodac_domain.diary.controller.diary.DiaryRequest;
import com.example.nyangtodac_domain.diary.controller.diary.DiaryResponse;
import com.example.nyangtodac_domain.diary.domain.Diary;
import com.example.nyangtodac_domain.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class DiaryService {

    private final DiaryRepository diaryRepository;

    public CreateDiaryResponse createDiary(DiaryRequest request, User user) {
        Diary diary = new Diary(user, request.getEmotion(), request.getContent());
        diary = diaryRepository.save(diary);
        return new CreateDiaryResponse(diary);
    }

    public DiaryResponse getDiary(Long diaryId, User user) {
        Diary diary = diaryRepository.findById(diaryId)
            .orElseThrow(() -> new RuntimeException("다이어리를 찾을 수 없습니다"));

        diary.validateAuthor(user);
        return new DiaryResponse(diary);
    }

}
