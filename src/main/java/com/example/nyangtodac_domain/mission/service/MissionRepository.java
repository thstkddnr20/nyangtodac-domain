package com.example.nyangtodac_domain.mission.service;

import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.plan.domain.MissionType;

import java.util.Optional;

public interface MissionRepository {

    Optional<Mission> findByIdAndType(Long missionId, MissionType missionType);

}
