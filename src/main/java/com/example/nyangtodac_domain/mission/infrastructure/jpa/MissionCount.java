package com.example.nyangtodac_domain.mission.infrastructure.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class MissionCount {
    @Column(nullable = false)
    private Integer exposureCount;

    @Column(nullable = false)
    private Integer selectionCount;

    @Column(nullable = false)
    private Integer completionCount;



    public MissionCount() {
        this.exposureCount = 0;
        this.selectionCount = 0;
        this.completionCount = 0;
    }
}
