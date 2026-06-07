package com.tbs.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class PackageRequestDTO {
	private String packageName;

    private String description;

    @Min(1)
    private Integer durationDays;

    @Min(1)
    private Double price;
    
    private LocalDate startDate;

    private LocalDate endDate;

    @Min(1)
    private Integer totalSeats;

    private Long destinationId;
}
