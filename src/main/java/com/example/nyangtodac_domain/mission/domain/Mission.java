package com.example.nyangtodac_domain.mission.domain;

import java.util.List;
import lombok.Getter;

@Getter
public class Mission {
    private Long id;
    private String content;
    private MissionCategoryEnum category;
    private Integer missionLevel;
    private MissionScore missionScore;
    private MissionCount missionCount;
    private List<MissionTag> tags;

    public Mission(Long id, String content, MissionCategoryEnum category, Integer missionLevel,
        MissionScore missionScore, MissionCount missionCount, List<MissionTag> tags) {
        this.id = id;
        this.content = content;
        this.category = category;
        this.missionLevel = missionLevel;
        this.missionScore = missionScore;
        this.missionCount = missionCount;
        this.tags = tags;
    }
}
