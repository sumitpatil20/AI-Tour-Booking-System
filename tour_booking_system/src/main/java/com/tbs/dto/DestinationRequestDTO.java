package com.tbs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DestinationRequestDTO {
	private String destinationName;
	private String country;
	private String state;
	private String city;
	private String description;
	private String bestSeason;

}
