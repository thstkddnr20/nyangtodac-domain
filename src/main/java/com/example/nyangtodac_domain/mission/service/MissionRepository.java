package com.example.nyangtodac_domain.mission.service;

import com.example.nyangtodac_domain.mission.domain.Mission;
import java.util.Optional;

public interface MissionRepository {

    Optional<Mission> findById(Long missionId);

}
