package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WishlistResponseDTO {

	private Long wishlistId;

	private Long packageId;

	private String packageName;

	private Double price;

	private String destinationName;
}
