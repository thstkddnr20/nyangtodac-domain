package com.example.nyangtodac_domain.diary.service;

import com.example.nyangtodac_domain.diary.domain.Diary;
import java.util.Optional;

public interface DiaryRepository {

    Diary save(Diary diary);

    Optional<Diary> findById(Long diaryId);
}
