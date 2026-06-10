package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.BookingResponseDTO;
import com.tbs.dto.PlannerDashboardDTO;
import com.tbs.entities.Booking;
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

	private final ModelMapper mapper;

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

	@Override
	public List<BookingResponseDTO> getMyBookings(String email) {

		User planner = userRepo.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("Planner not found"));

		return bookingRepo.findBookingsByPlannerId(planner.getId()).stream().map(this::convertToDto).toList();
	}

	private BookingResponseDTO convertToDto(Booking booking) {

		BookingResponseDTO dto = new BookingResponseDTO();

		dto.setBookingId(booking.getId());

		dto.setBookingNo(booking.getBookingNo());

		dto.setPackageName(booking.getTourPackage().getPackageName());

		dto.setCustomerName(booking.getCustomer().getFullName());

		dto.setTravellers(booking.getTravellers());

		dto.setTotalAmount(booking.getTotalAmount());

		dto.setStatus(booking.getStatus());

		dto.setMobile(booking.getCustomer().getMobile());

		return dto;
	}
}