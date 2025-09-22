package com.example.nyangtodac_domain.mission.infrastructure;

import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.mission.infrastructure.jpa.MissionEntity;
import com.example.nyangtodac_domain.mission.infrastructure.jpa.MissionJpaRepository;
import com.example.nyangtodac_domain.mission.service.MissionRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class MissionRepositoryImpl implements MissionRepository {

    private final MissionJpaRepository missionJpaRepository;

    @Override
    public Optional<Mission> findById(Long missionId) {
        return missionJpaRepository.findById(missionId).map(MissionEntity::toModel);
    }
}
