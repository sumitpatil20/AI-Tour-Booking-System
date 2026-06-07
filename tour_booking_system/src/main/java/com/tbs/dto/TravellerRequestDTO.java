package com.tbs.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TravellerRequestDTO {

	@NotBlank
	private String travellerName;

	@NotNull
	@Min(1)
	private Integer age;

	@NotBlank
	private String gender;
}