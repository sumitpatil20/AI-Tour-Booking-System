package com.tbs.service;

import java.util.List;

import com.tbs.dto.PackageItineraryRequestDTO;
import com.tbs.dto.PackageItineraryResponseDTO;

public interface PackageItineraryService {
	PackageItineraryResponseDTO addItinerary(Long packageId, PackageItineraryRequestDTO dto);

	List<PackageItineraryResponseDTO> getItineraryByPackage(Long packageId);

	PackageItineraryResponseDTO updateItinerary(Long itineraryId, PackageItineraryRequestDTO dto);

	String deleteItinerary(Long itineraryId);
}
