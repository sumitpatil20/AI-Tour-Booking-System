package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.AdminDashboardDTO;
import com.tbs.dto.PackageResponseDTO;
import com.tbs.entities.TourPackage;
import com.tbs.enums.PackageStatus;
import com.tbs.enums.Role;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.BookingRepository;
import com.tbs.repository.PaymentRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.repository.UserRepository;
import com.tbs.service.AdminService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

	private final TourPackageRepository packageRepo;

	private final UserRepository userRepo;

	private final BookingRepository bookingRepo;

	private final PaymentRepository paymentRepo;

	private final ModelMapper mapper;

	@Override
	public List<PackageResponseDTO> getPendingPackages() {

		return packageRepo.findByStatusAndIsActiveTrue(PackageStatus.PENDING_APPROVAL).stream()
				.map(pkg -> mapper.map(pkg, PackageResponseDTO.class)).toList();
	}

	@Override
	public String approvePackage(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		tourPackage.setStatus(PackageStatus.APPROVED);

		packageRepo.save(tourPackage);

		return "Package Approved Successfully";
	}

	@Override
	public String rejectPackage(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		tourPackage.setStatus(PackageStatus.REJECTED);

		packageRepo.save(tourPackage);

		return "Package Rejected Successfully";
	}

	@Override
	public AdminDashboardDTO getDashboard() {

		AdminDashboardDTO dto = new AdminDashboardDTO();

		dto.setTotalCustomers(userRepo.countByUserRoleAndIsActiveTrue(Role.CUSTOMER));

		dto.setTotalPlanners(userRepo.countByUserRoleAndIsActiveTrue(Role.PLANNER));

		dto.setTotalPackages(packageRepo.countByIsActiveTrue());

		dto.setApprovedPackages(packageRepo.countByStatusAndIsActiveTrue(PackageStatus.APPROVED));

		dto.setPendingPackages(packageRepo.countByStatusAndIsActiveTrue(PackageStatus.PENDING_APPROVAL));

		dto.setTotalBookings(bookingRepo.countByIsActiveTrue());

		dto.setTotalRevenue(paymentRepo.getTotalRevenue());

		return dto;
	}
}
