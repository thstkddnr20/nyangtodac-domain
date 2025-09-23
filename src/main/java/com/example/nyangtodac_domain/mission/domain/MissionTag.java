package com.example.nyangtodac_domain.mission.domain;

import lombok.Getter;

@Getter
public class MissionTag {
    private Long id;
    private String name;

    public MissionTag(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
