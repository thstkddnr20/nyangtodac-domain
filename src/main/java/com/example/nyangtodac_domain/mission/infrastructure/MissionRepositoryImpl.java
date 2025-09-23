package com.example.nyangtodac_domain.mission.infrastructure;

import com.example.nyangtodac_domain.custommission.infrastructure.jpa.CustomMissionEntity;
import com.example.nyangtodac_domain.custommission.infrastructure.jpa.CustomMissionJpaRepository;
import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.mission.infrastructure.jpa.RegularMissionEntity;
import com.example.nyangtodac_domain.mission.infrastructure.jpa.RegularMissionJpaRepository;
import com.example.nyangtodac_domain.mission.service.MissionRepository;
import com.example.nyangtodac_domain.plan.domain.MissionType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MissionRepositoryImpl implements MissionRepository {

    private final CustomMissionJpaRepository customMissionJpaRepository;
    private final RegularMissionJpaRepository regularMissionJpaRepository;

    @Override
    public Optional<Mission> findByIdAndType(Long missionId, MissionType missionType) {
        if (missionType == MissionType.REGULAR) {
            return regularMissionJpaRepository.findById(missionId).map(RegularMissionEntity::toModel);
        }
        else {
            return customMissionJpaRepository.findById(missionId).map(CustomMissionEntity::toModel);
        }
    }
}
