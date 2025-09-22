package com.example.nyangtodac_domain.mission.infrastructure.jpa.tag;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mission_tag")
//tag의 정보를 가져와 mission_tag로 생성
public class MissionTag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    protected MissionTag() {
    }

    public MissionTag(String name) {
        this.name = name;
    }
}
