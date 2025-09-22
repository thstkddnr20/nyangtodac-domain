package com.example.nyangtodac_domain.mission.infrastructure.jpa;

import com.example.nyangtodac_domain.mission.infrastructure.jpa.tag.MissionTag;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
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

    //??????
    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "sentimentScore", column = @Column(nullable = false)),
        @AttributeOverride(name = "energyScore", column = @Column(nullable = false)),
        @AttributeOverride(name = "cognitiveScore", column = @Column(nullable = false)),
        @AttributeOverride(name = "relationshipScore", column = @Column(nullable = false)),
        @AttributeOverride(name = "stressScore", column = @Column(nullable = false)),
        @AttributeOverride(name = "employmentScore", column = @Column(nullable = false))
    })
    private MissionScore missionScore;

    @Embedded
    private MissionCount missionCount;

    @OneToMany
    private List<MissionTag> missionTags = new ArrayList<>();

    protected MissionEntity() {
    }

    public MissionEntity(String content, MissionCategoryEnum category, Integer missionLevel,
                         MissionScore missionScore) {
        this.content = content;
        this.category = category;
        this.missionLevel = missionLevel;
        this.missionScore = missionScore;
        this.missionCount = new MissionCount();
    }
}
