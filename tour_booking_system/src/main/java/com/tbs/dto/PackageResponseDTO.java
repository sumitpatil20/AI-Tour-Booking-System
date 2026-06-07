package com.tbs.dto;

import java.time.LocalDate;

import com.tbs.enums.PackageStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PackageResponseDTO {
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

	    private String destinationName;

	    private String plannerName;
}
