package com.tbs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DestinationResponseDTO {
	private Long id;
	private String destinationName;
	private String country;
	private String state;
	private String city;
	private String description;
	private String bestSeason;
}
