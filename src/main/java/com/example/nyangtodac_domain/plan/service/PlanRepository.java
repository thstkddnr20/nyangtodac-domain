package com.example.nyangtodac_domain.plan.service;

import com.example.nyangtodac_domain.plan.domain.Plan;
import com.example.nyangtodac_domain.plan.domain.TodayPlans;
import com.example.nyangtodac_domain.user.domain.User;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    TodayPlans findTodayPlans(User user);

    void saveAll(List<Plan> plans);

    Plan save(Plan plan);

    Optional<Plan> findById(Long planId);

}
