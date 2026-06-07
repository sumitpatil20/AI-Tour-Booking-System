package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NotificationResponseDTO {

	private Long id;
	
	private String title;
	
	private String message;
}
