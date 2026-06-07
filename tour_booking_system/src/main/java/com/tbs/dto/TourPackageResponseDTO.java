package com.tbs.dto;

import java.time.LocalDate;
import java.util.List;

import com.tbs.enums.PackageStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TourPackageResponseDTO {

	private Long id;

	private String packageName;

	private String description;

	private Integer durationDays;

	private Double price;

	private Integer totalSeats;

	private Integer availableSeats;

	private LocalDate startDate;

	private LocalDate endDate;

	private PackageStatus status;

	// Planner Info
	private Long plannerId;

	private String plannerName;

	// Destination Info
	private Long destinationId;

	private String destinationName;

	private String city;

	private String state;

	private String country;
	
	// image
	
    private String thumbnailImage;

	private List<String> imageUrls;
}