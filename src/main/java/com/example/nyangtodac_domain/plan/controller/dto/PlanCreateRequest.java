package com.example.nyangtodac_domain.plan.controller.dto;

import com.example.nyangtodac_domain.plan.domain.MissionType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlanCreateRequest {

    private Long missionId;
    private MissionType missionType;
}
