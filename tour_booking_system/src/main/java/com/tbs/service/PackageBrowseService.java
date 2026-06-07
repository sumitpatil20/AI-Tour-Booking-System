package com.tbs.service;

import java.util.List;

import com.tbs.dto.TourPackageResponseDTO;

public interface PackageBrowseService {

	List<TourPackageResponseDTO> getAllPackages();

	TourPackageResponseDTO getPackageDetails(Long packageId);

	List<TourPackageResponseDTO> getPackagesByDestination(Long destinationId);

	List<TourPackageResponseDTO> searchByPrice(Double maxPrice);

	List<TourPackageResponseDTO> searchByDuration(Integer days);

	List<TourPackageResponseDTO> searchByKeyword(String keyword);
}