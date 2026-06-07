package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminDashboardDTO {

	private Long totalCustomers;

	private Long totalPlanners;

	private Long totalPackages;

	private Long pendingPackages;

	private Long approvedPackages;

	private Long totalBookings;
	
	private Double totalRevenue;
}