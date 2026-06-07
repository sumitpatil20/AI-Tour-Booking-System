package com.tbs.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PackageImageRequestDTO {
	
    @NotBlank(message = "Image URL is required")
    private String imageUrl;

}
