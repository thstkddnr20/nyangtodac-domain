package com.example.nyangtodac_domain.diary.infrastructure;

import com.example.nyangtodac_domain.diary.domain.Diary;
import com.example.nyangtodac_domain.diary.infrastructure.jpa.DiaryEntity;
import com.example.nyangtodac_domain.diary.infrastructure.jpa.DiaryJpaRepository;
import com.example.nyangtodac_domain.diary.service.DiaryRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class DiaryRepositoryImpl implements DiaryRepository {

    private final DiaryJpaRepository diaryJpaRepository;

    @Override
    public Diary save(Diary diary) {
        return diaryJpaRepository.save(DiaryEntity.fromModel(diary)).toModel();
    }

    @Override
    public Optional<Diary> findById(Long diaryId) {
        return diaryJpaRepository.findById(diaryId).map(DiaryEntity::toModel);
    }
}
