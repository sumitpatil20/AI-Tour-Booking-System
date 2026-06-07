package com.tbs.service;

import java.util.List;

import com.tbs.dto.TravellerRequestDTO;
import com.tbs.dto.TravellerResponseDTO;

public interface TravellerService {

	TravellerResponseDTO addTraveller(Long bookingId, TravellerRequestDTO dto);

	List<TravellerResponseDTO> getTravellersByBooking(Long bookingId);

	TravellerResponseDTO updateTraveller(Long travellerId, TravellerRequestDTO dto);

	String deleteTraveller(Long travellerId);
}
