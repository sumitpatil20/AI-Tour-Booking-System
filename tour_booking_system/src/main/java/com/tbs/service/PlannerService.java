package com.tbs.service;

import java.util.List;

import com.tbs.dto.BookingResponseDTO;
import com.tbs.dto.PlannerDashboardDTO;

public interface PlannerService {

	PlannerDashboardDTO getDashboard(String plannerEmail);
	
	List<BookingResponseDTO> getMyBookings(String email);
}
