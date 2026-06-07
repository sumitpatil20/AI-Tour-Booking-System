package com.tbs.service;

import java.util.List;

import com.tbs.dto.DestinationRequestDTO;
import com.tbs.dto.DestinationResponseDTO;

public interface DestinationService {
	
	DestinationResponseDTO addDestination(DestinationRequestDTO dto);

	DestinationResponseDTO getDestinationById(Long destinationId);

	List<DestinationResponseDTO> getAllDestinations();

	DestinationResponseDTO updateDestination(Long destinationId, DestinationRequestDTO dto);

	String deleteDestination(Long destinationId);
}
