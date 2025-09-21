package com.example.nyangtodac_domain.domain.plan;

import com.example.nyangtodac_domain.domain.common.BaseEntity;
import com.example.nyangtodac_domain.domain.mission.MissionCategoryEnum;
import com.example.nyangtodac_domain.domain.user.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "plan")
//content, category, isDone만 있어도 충분하다고 생각
//mission, customMission을 연관관계로 맺고있게 되면 미션을 삭제해야 하는 일이 생길 때 지장이 있음
//mission또는 customMission의 정보를 받아와서 객체를 생성하는 것이 올바르다
//UserMission이라는 이름이 명확하지 않아 Plan으로 변경
public class Plan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private MissionCategoryEnum category;

    @Column(nullable = false)
    private Boolean isDone = false;

    protected Plan() {
    }

    public Plan(User user, String content, MissionCategoryEnum category) {
        this.user = user;
        this.content = content;
        this.category = category;
    }

    public void updateDone(Boolean done) {
        this.isDone = done;
    }
}