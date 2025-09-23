package com.example.nyangtodac_domain.plan.service;

import com.example.nyangtodac_domain.mission.domain.Mission;
import com.example.nyangtodac_domain.mission.service.MissionRepository;
import com.example.nyangtodac_domain.plan.controller.dto.PlanCreateRequest;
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

    public void addMissionToPlan(PlanCreateRequest request, User user) {
        Mission mission = missionRepository.findByIdAndType(request.getMissionId(), request.getMissionType()).orElseThrow(() -> new RuntimeException("Mission Not Found"));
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

}
