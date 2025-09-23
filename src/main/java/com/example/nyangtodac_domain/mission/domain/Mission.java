package com.example.nyangtodac_domain.mission.domain;

import com.example.nyangtodac_domain.plan.domain.MissionType;
import com.example.nyangtodac_domain.plan.domain.Plan;
import com.example.nyangtodac_domain.user.domain.User;

public interface Mission {
    Long getId();
    String getContent();
    MissionCategoryEnum getCategory();

    MissionType getMissionType();

    Plan toPlan(User user);
}
