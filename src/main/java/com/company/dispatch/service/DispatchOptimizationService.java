package com.company.dispatch.service;

import com.company.dispatch.model.DispatchPlan;

import java.util.List;

public interface DispatchOptimizationService {

    List<DispatchPlan> generateDispatchPlan();
}
