package com.example.nyangtodac_domain.mission.infrastructure.jpa;

import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.mission.domain.MissionCategoryEnum;
import com.example.nyangtodac_domain.mission.domain.MissionCount;
import com.example.nyangtodac_domain.mission.domain.MissionScore;
import com.example.nyangtodac_domain.mission.domain.MissionTag;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;

@Getter
@Entity
@Table(name = "missions")
public class MissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MissionCategoryEnum category;

    @Column(name = "mission_level", nullable = false)
    private Integer missionLevel;

    @Embedded
    private MissionScore missionScore;

    @Embedded
    private MissionCount missionCount;

    @OneToMany
    private List<MissionTag> missionTags = new ArrayList<>();

    protected MissionEntity() {
    }

    private MissionEntity(Long id, String content, MissionCategoryEnum category,
        Integer missionLevel,
        MissionScore missionScore, MissionCount missionCount, List<MissionTag> missionTags) {
        this.id = id;
        this.content = content;
        this.category = category;
        this.missionLevel = missionLevel;
        this.missionScore = missionScore;
        this.missionCount = missionCount;
        this.missionTags = missionTags;
    }

    public static MissionEntity fromModel(Mission mission) {
        return new MissionEntity(mission.getId(), mission.getContent(), mission.getCategory(),
            mission.getMissionLevel(), mission.getMissionScore(), mission.getMissionCount(),
            mission.getTags());
    }

    public Mission toModel() {
        return new Mission(id, content, category, missionLevel, missionScore, missionCount,
            missionTags);
    }
}
