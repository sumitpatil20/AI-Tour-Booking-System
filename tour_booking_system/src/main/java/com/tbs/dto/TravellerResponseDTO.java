package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TravellerResponseDTO {

	private Long travellerId;

	private String travellerName;

	private Integer age;

	private String gender;

	private Long bookingId;
}
