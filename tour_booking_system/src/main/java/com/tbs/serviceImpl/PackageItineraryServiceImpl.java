package com.tbs.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.PackageItineraryRequestDTO;
import com.tbs.dto.PackageItineraryResponseDTO;
import com.tbs.entities.PackageItinerary;
import com.tbs.entities.TourPackage;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.PackageItineraryRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.service.PackageItineraryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PackageItineraryServiceImpl implements PackageItineraryService {

	private final PackageItineraryRepository itineraryRepo;

	private final TourPackageRepository packageRepo;

	private final ModelMapper mapper;

	@Override
	public PackageItineraryResponseDTO addItinerary(Long packageId, PackageItineraryRequestDTO dto) {

		TourPackage tourPackage = packageRepo.findById(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package Not Found"));

		Optional<PackageItinerary> existingItinerary = itineraryRepo.findByTourPackageIdAndDayNo(packageId,
				dto.getDayNo());

		if (existingItinerary.isPresent()) {

			throw new RuntimeException("Itinerary already exists for Day " + dto.getDayNo());
		}

		PackageItinerary itinerary = new PackageItinerary();

		itinerary.setTourPackage(tourPackage);

		itinerary.setDayNo(dto.getDayNo());

		itinerary.setTitle(dto.getTitle());

		itinerary.setDescription(dto.getDescription());

		itinerary = itineraryRepo.save(itinerary);

		return mapper.map(itinerary, PackageItineraryResponseDTO.class);
	}

	@Override
	public List<PackageItineraryResponseDTO> getItineraryByPackage(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		return itineraryRepo.findByTourPackageAndIsActiveTrue(tourPackage).stream()
				.map(itinerary -> mapper.map(itinerary, PackageItineraryResponseDTO.class)).toList();
	}

	@Override
	public PackageItineraryResponseDTO updateItinerary(Long itineraryId, PackageItineraryRequestDTO dto) {

		PackageItinerary itinerary = itineraryRepo.findByIdAndIsActiveTrue(itineraryId)
				.orElseThrow(() -> new ResourceNotFoundException("Itinerary not found"));

		mapper.map(dto, itinerary);

		Optional<PackageItinerary> existing = itineraryRepo.findByTourPackageIdAndDayNo(
				itinerary.getTourPackage().getId(),

				dto.getDayNo());

		if (existing.isPresent() && !existing.get().getId().equals(itineraryId)) {

			throw new RuntimeException("Day already exists");
		}
		return mapper.map(itineraryRepo.save(itinerary), PackageItineraryResponseDTO.class);
	}

	@Override
	public String deleteItinerary(Long itineraryId) {

		PackageItinerary itinerary = itineraryRepo.findByIdAndIsActiveTrue(itineraryId)
				.orElseThrow(() -> new ResourceNotFoundException("Itinerary not found"));

		itinerary.setIsActive(false);

		itineraryRepo.save(itinerary);

		return "Itinerary Deleted Successfully";
	}
}
