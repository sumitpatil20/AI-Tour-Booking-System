package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.tbs.dto.DestinationRequestDTO;
import com.tbs.dto.DestinationResponseDTO;
import com.tbs.entities.Destination;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.DestinationRepository;
import com.tbs.service.DestinationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DestinationServiceImpl implements DestinationService {

	private final DestinationRepository destinationRepo;

	private final ModelMapper mapper;

	@Override
	public DestinationResponseDTO addDestination(DestinationRequestDTO dto) {

		Destination destination = mapper.map(dto, Destination.class);

		Destination savedDestination = destinationRepo.save(destination);

		return mapper.map(savedDestination, DestinationResponseDTO.class);
	}

	@Override
	public DestinationResponseDTO getDestinationById(Long destinationId) {

		Destination destination = destinationRepo.findByIdAndIsActiveTrue(destinationId)
				.orElseThrow(() -> new ResourceNotFoundException("Destination not found"));

		return mapper.map(destination, DestinationResponseDTO.class);
	}

	@Override
	public List<DestinationResponseDTO> getAllDestinations() {

		return destinationRepo.findByIsActiveTrue().stream()
				.map(destination -> mapper.map(destination, DestinationResponseDTO.class)).toList();
	}

	@Override
	public DestinationResponseDTO updateDestination(Long destinationId, DestinationRequestDTO dto) {

		Destination destination = destinationRepo.findById(destinationId)
				.orElseThrow(() -> new ResourceNotFoundException("Destination not found with id : " + destinationId));

		mapper.map(dto, destination);

		Destination updatedDestination = destinationRepo.save(destination);

		return mapper.map(updatedDestination, DestinationResponseDTO.class);
	}

	@Override
	public String deleteDestination(Long destinationId) {

		Destination destination = destinationRepo.findByIdAndIsActiveTrue(destinationId)
				.orElseThrow(() -> new ResourceNotFoundException("Destination not found with id : " + destinationId));

		destination.setIsActive(false);

		destinationRepo.save(destination);

		return "Destination Deactivated Successfully";
	}
}