package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewResponseDTO {

	private Long reviewId;

	private Integer rating;

	private String reviewText;

	private String customerName;

	private Long packageId;

	private String packageName;
}