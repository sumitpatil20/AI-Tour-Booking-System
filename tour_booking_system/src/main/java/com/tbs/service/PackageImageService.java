package com.tbs.service;

import java.util.List;

import com.tbs.dto.PackageImageRequestDTO;
import com.tbs.dto.PackageImageResponseDTO;

public interface PackageImageService {
	PackageImageResponseDTO addImage(Long packageId, PackageImageRequestDTO dto);

	List<PackageImageResponseDTO> getImagesByPackage(Long packageId);

	String deleteImage(Long imageId);
}
