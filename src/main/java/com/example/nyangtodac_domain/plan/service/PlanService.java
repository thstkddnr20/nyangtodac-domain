package com.example.nyangtodac_domain.plan.service;

import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.mission.service.MissionRepository;
import com.example.nyangtodac_domain.plan.domain.TodayPlans;
import com.example.nyangtodac_domain.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PlanService {

    private final PlanRepository planRepository;
    private final MissionRepository missionRepository;

    public void addMissionToPlan(Long missionId, User user) {
        Mission mission = getMissionById(missionId);
        TodayPlans todayPlans = planRepository.findTodayPlans(user);
        todayPlans.addMission(mission);
        planRepository.saveAll(todayPlans.getPlans());
    }

    public void updatePlanStatus(Long planId, boolean isDone, User user) {
        TodayPlans todayPlans = planRepository.findTodayPlans(user);
        todayPlans.updateDone(planId, isDone);
        planRepository.saveAll(todayPlans.getPlans());
    }

    public void deletePlan(Long planId, User user) {
        TodayPlans todayPlans = planRepository.findTodayPlans(user);
        todayPlans.deletePlan(planId);
        planRepository.saveAll(todayPlans.getPlans());
    }

    private Mission getMissionById(Long missionId) {
        return missionRepository.findById(missionId)
            .orElseThrow(() -> new RuntimeException("미션이 존재하지 않습니다."));
    }

}
