package com.tbs.config;

import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tbs.dto.PackageResponseDTO;
import com.tbs.entities.TourPackage;

@Configuration
public class AppConfig {

	@Bean
	ModelMapper modelMapper() {

		ModelMapper mapper = new ModelMapper();

		mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT)
				.setPropertyCondition(Conditions.isNotNull());

		mapper.typeMap(TourPackage.class, PackageResponseDTO.class).addMappings(m -> {

			m.map(src -> src.getPlanner().getFullName(), PackageResponseDTO::setPlannerName);

			m.map(src -> src.getDestination().getDestinationName(), PackageResponseDTO::setDestinationName);

		});
		return mapper;
	}
}