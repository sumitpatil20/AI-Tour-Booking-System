package com.tbs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AIRequestDTO {

    @NotBlank
    private String destination;

    @NotNull
    private Integer days;

    @NotNull
    private Double budget;

    private String interests;
}
