package com.tbs.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PackageImageResponseDTO {

	private Long id;

    private String imageUrl;

    private Long packageId;
}
