package com.tbs.service;

import java.util.List;

import com.tbs.dto.PackageRequestDTO;
import com.tbs.dto.PackageResponseDTO;

public interface TourPackageService {
	PackageResponseDTO createPackage(PackageRequestDTO dto, String plannerEmail);

	PackageResponseDTO getPackageById(Long packageId);

	List<PackageResponseDTO> getAllPackages();

	List<PackageResponseDTO> getMyPackages(String plannerEmail);

	PackageResponseDTO updatePackage(Long packageId, PackageRequestDTO dto);

	String deletePackage(Long packageId);
}
