package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.TourPackageResponseDTO;
import com.tbs.entities.Destination;
import com.tbs.entities.PackageImage;
import com.tbs.entities.TourPackage;
import com.tbs.enums.PackageStatus;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.DestinationRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.service.PackageBrowseService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PackageBrowseServiceImpl implements PackageBrowseService {

	private final TourPackageRepository packageRepo;

	private final DestinationRepository destinationRepo;

	private final ModelMapper mapper;

	@Override
	public List<TourPackageResponseDTO> getAllPackages() {

		return packageRepo.findByStatusAndIsActiveTrue(PackageStatus.APPROVED).stream().map(this::convertToResponse)
				.toList();
	}

	@Override
	public TourPackageResponseDTO getPackageDetails(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		return convertToResponse(tourPackage);
	}

	@Override
	public List<TourPackageResponseDTO> getPackagesByDestination(Long destinationId) {

		Destination destination = destinationRepo.findByIdAndIsActiveTrue(destinationId)
				.orElseThrow(() -> new ResourceNotFoundException("Destination not found"));

		return packageRepo.findByDestinationAndStatusAndIsActiveTrue(destination, PackageStatus.APPROVED).stream()
				.map(this::convertToResponse).toList();
	}

	@Override
	public List<TourPackageResponseDTO> searchByPrice(Double maxPrice) {

		return packageRepo.findByPriceLessThanEqualAndStatusAndIsActiveTrue(maxPrice, PackageStatus.APPROVED).stream()
				.map(this::convertToResponse).toList();
	}

	@Override
	public List<TourPackageResponseDTO> searchByDuration(Integer days) {

		return packageRepo.findByDurationDaysAndStatusAndIsActiveTrue(days, PackageStatus.APPROVED).stream()
				.map(this::convertToResponse).toList();
	}

	@Override
	public List<TourPackageResponseDTO> searchByKeyword(String keyword) {

		return packageRepo
				.findByPackageNameContainingIgnoreCaseAndStatusAndIsActiveTrue(keyword, PackageStatus.APPROVED).stream()
				.map(this::convertToResponse).toList();
	}

	private TourPackageResponseDTO convertToResponse(TourPackage tourPackage) {

		TourPackageResponseDTO dto = mapper.map(tourPackage, TourPackageResponseDTO.class);

		dto.setPlannerId(tourPackage.getPlanner().getId());

		dto.setPlannerName(tourPackage.getPlanner().getFullName());

		dto.setDestinationId(tourPackage.getDestination().getId());

		dto.setDestinationName(tourPackage.getDestination().getDestinationName());

		dto.setCity(tourPackage.getDestination().getCity());

		dto.setState(tourPackage.getDestination().getState());

		dto.setCountry(tourPackage.getDestination().getCountry());

		if (tourPackage.getImages() != null && !tourPackage.getImages().isEmpty()) {

			dto.setThumbnailImage(tourPackage.getImages().stream().filter(img -> img.getImageUrl().startsWith("http"))
					.findFirst().map(PackageImage::getImageUrl).orElse(null));
			dto.setImageUrls(tourPackage.getImages().stream().map(img -> img.getImageUrl()).toList());
		}

		return dto;
	}
}