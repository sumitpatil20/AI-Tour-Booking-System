package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.PackageImageRequestDTO;
import com.tbs.dto.PackageImageResponseDTO;
import com.tbs.entities.PackageImage;
import com.tbs.entities.TourPackage;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.PackageImageRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.service.PackageImageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PackageImageServiceImpl implements PackageImageService {

	private final PackageImageRepository imageRepo;

	private final TourPackageRepository packageRepo;

	private final ModelMapper mapper;

	@Override
	public PackageImageResponseDTO addImage(Long packageId, PackageImageRequestDTO dto) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		PackageImage image = new PackageImage();

		System.out.println("Before = " + image.getImageUrl());

		image.setImageUrl(dto.getImageUrl());

		System.out.println("After = " + image.getImageUrl());

		System.out.println("DTO = " + dto.getImageUrl());
		System.out.println("================================");
		System.out.println("DTO Object = " + dto);
		System.out.println("Image URL = " + dto.getImageUrl());
		System.out.println("================================");
		System.out.println("Entity Image URL = " + image.getImageUrl());

		image.setTourPackage(tourPackage);

		PackageImage savedImage = imageRepo.save(image);

		PackageImageResponseDTO response = mapper.map(savedImage, PackageImageResponseDTO.class);

		response.setPackageId(packageId);

		return response;
	}

	@Override
	public List<PackageImageResponseDTO> getImagesByPackage(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		return imageRepo.findByTourPackageAndIsActiveTrue(tourPackage).stream().map(image -> {

			PackageImageResponseDTO dto = mapper.map(image, PackageImageResponseDTO.class);

			dto.setPackageId(packageId);

			return dto;

		}).toList();
	}

	@Override
	public String deleteImage(Long imageId) {

		PackageImage image = imageRepo.findByIdAndIsActiveTrue(imageId)
				.orElseThrow(() -> new ResourceNotFoundException("Image not found"));

		image.setIsActive(false);

		imageRepo.save(image);

		return "Image Deleted Successfully";
	}
}