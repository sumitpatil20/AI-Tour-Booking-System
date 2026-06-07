package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlannerDashboardDTO {

	private Long myPackages;

	private Long approvedPackages;

	private Long pendingPackages;

	private Long rejectedPackages;

	private Long totalBookings;
}
