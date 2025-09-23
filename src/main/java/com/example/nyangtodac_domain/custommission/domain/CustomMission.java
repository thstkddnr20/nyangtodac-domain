package com.example.nyangtodac_domain.custommission.domain;

import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.mission.domain.MissionCategoryEnum;
import com.example.nyangtodac_domain.plan.domain.MissionType;
import com.example.nyangtodac_domain.plan.domain.Plan;
import com.example.nyangtodac_domain.user.domain.User;
import lombok.Getter;

@Getter
public class CustomMission implements Mission {
    private Long id;

    private String content;
    private MissionCategoryEnum category;
    private User author;

    private CustomMissionStateEnum state;

    @Override
    public Plan toPlan(User user) {
        return new Plan(this, user);
    }

    @Override
    public MissionType getMissionType() {
        return MissionType.CUSTOM;
    }

    public CustomMission(Long id, String content, MissionCategoryEnum category, User author, CustomMissionStateEnum state) {
        this.id = id;
        this.content = content;
        this.category = category;
        this.author = author;
        this.state = state;
    }
}
