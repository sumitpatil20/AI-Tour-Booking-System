package com.tbs.serviceImpl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.PlannerDashboardDTO;
import com.tbs.entities.User;
import com.tbs.enums.PackageStatus;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.BookingRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.repository.UserRepository;
import com.tbs.service.PlannerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlannerServiceImpl implements PlannerService {

	private final UserRepository userRepo;

	private final TourPackageRepository packageRepo;

	private final BookingRepository bookingRepo;

	@Override
	public PlannerDashboardDTO getDashboard(String plannerEmail) {

		User planner = userRepo.findByEmail(plannerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Planner not found"));

		PlannerDashboardDTO dto = new PlannerDashboardDTO();

		dto.setMyPackages(packageRepo.countByPlannerAndIsActiveTrue(planner));

		dto.setApprovedPackages(packageRepo.countByPlannerAndStatusAndIsActiveTrue(planner, PackageStatus.APPROVED));

		dto.setPendingPackages(
				packageRepo.countByPlannerAndStatusAndIsActiveTrue(planner, PackageStatus.PENDING_APPROVAL));

		dto.setRejectedPackages(packageRepo.countByPlannerAndStatusAndIsActiveTrue(planner, PackageStatus.REJECTED));

		dto.setTotalBookings(bookingRepo.countBookingsByPlanner(planner));

		return dto;
	}
}