package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.PackageRequestDTO;
import com.tbs.dto.PackageResponseDTO;
import com.tbs.entities.Destination;
import com.tbs.entities.TourPackage;
import com.tbs.entities.User;
import com.tbs.enums.PackageStatus;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.DestinationRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.repository.UserRepository;
import com.tbs.service.TourPackageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TourPackageServiceImpl implements TourPackageService {

	private final TourPackageRepository packageRepo;
	private final DestinationRepository destinationRepo;
	private final UserRepository userRepo;
	private final ModelMapper mapper;

	
	@Override
	@Transactional
	public PackageResponseDTO createPackage(PackageRequestDTO dto, String plannerEmail) {

		User planner = userRepo.findByEmail(plannerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Planner not found"));

		Destination destination = destinationRepo.findByIdAndIsActiveTrue(dto.getDestinationId())
				.orElseThrow(() -> new ResourceNotFoundException("Destination not found"));

		TourPackage tourPackage = mapper.map(dto, TourPackage.class);

		tourPackage.setPlanner(planner);

		tourPackage.setDestination(destination);

		tourPackage.setAvailableSeats(dto.getTotalSeats());

		tourPackage.setStatus(PackageStatus.PENDING_APPROVAL);

		TourPackage savedPackage = packageRepo.save(tourPackage);

		return convertToResponse(savedPackage);
	}

	@Override
	public PackageResponseDTO getPackageById(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		return convertToResponse(tourPackage);
	}

	@Override
	public List<PackageResponseDTO> getAllPackages() {

		return packageRepo.findByIsActiveTrue().stream().map(this::convertToResponse).toList();
	}

	@Override
	public List<PackageResponseDTO> getMyPackages(String plannerEmail) {

		User planner = userRepo.findByEmail(plannerEmail)
				.orElseThrow(() -> new ResourceNotFoundException("Planner not found"));

		return packageRepo.findByPlannerAndIsActiveTrue(planner).stream().map(this::convertToResponse).toList();
	}

	@Override
	@Transactional
	public PackageResponseDTO updatePackage(Long packageId, PackageRequestDTO dto) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		Destination destination = destinationRepo.findByIdAndIsActiveTrue(dto.getDestinationId())
				.orElseThrow(() -> new ResourceNotFoundException("Destination not found"));

		mapper.map(dto, tourPackage);

		tourPackage.setDestination(destination);

		TourPackage updatedPackage = packageRepo.save(tourPackage);

		return convertToResponse(updatedPackage);
	}

	@Override
	@Transactional
	public String deletePackage(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		tourPackage.setIsActive(false);

		packageRepo.save(tourPackage);

		return "Package Deactivated Successfully";
	}

	private PackageResponseDTO convertToResponse(TourPackage tourPackage) {

		PackageResponseDTO dto = mapper.map(tourPackage, PackageResponseDTO.class);

		dto.setPlannerName(tourPackage.getPlanner().getFullName());

		dto.setDestinationName(tourPackage.getDestination().getDestinationName());

		return dto;
	}
}