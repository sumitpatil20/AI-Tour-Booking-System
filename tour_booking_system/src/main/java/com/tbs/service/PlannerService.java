package com.tbs.service;

import com.tbs.dto.PlannerDashboardDTO;

public interface PlannerService {

	PlannerDashboardDTO getDashboard(String plannerEmail);
}
