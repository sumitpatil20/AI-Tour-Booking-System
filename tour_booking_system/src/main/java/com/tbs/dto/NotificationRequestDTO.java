package com.tbs.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NotificationRequestDTO {

	@NotBlank
	private String title;
	
	@NotBlank
	private String message;
}
