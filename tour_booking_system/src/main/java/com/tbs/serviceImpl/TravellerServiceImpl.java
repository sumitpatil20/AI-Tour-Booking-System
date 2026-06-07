package com.tbs.serviceImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.TravellerRequestDTO;
import com.tbs.dto.TravellerResponseDTO;
import com.tbs.entities.Booking;
import com.tbs.entities.Traveller;
import com.tbs.enums.BookingStatus;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.BookingRepository;
import com.tbs.repository.TravellerRepository;
import com.tbs.service.TravellerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TravellerServiceImpl implements TravellerService {

	private final TravellerRepository travellerRepo;

	private final BookingRepository bookingRepo;

	private final ModelMapper mapper;

	@Override
	public TravellerResponseDTO addTraveller(Long bookingId, TravellerRequestDTO dto) {

		Booking booking = bookingRepo.findByIdAndIsActiveTrue(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

		if (booking.getStatus() == BookingStatus.CANCELLED) {

			throw new RuntimeException("Cannot add traveller to cancelled booking");
		}

		Traveller traveller = mapper.map(dto, Traveller.class);

		traveller.setBooking(booking);

		Traveller savedTraveller = travellerRepo.save(traveller);

		TravellerResponseDTO response = mapper.map(savedTraveller, TravellerResponseDTO.class);

		response.setBookingId(bookingId);

		return response;
	}

	@Override
	public List<TravellerResponseDTO> getTravellersByBooking(Long bookingId) {

		Booking booking = bookingRepo.findByIdAndIsActiveTrue(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

		return travellerRepo.findByBookingAndIsActiveTrue(booking).stream().map(traveller -> {

			TravellerResponseDTO dto = mapper.map(traveller, TravellerResponseDTO.class);

			dto.setBookingId(bookingId);

			return dto;
		}).toList();
	}

	@Override
	public TravellerResponseDTO updateTraveller(Long travellerId, TravellerRequestDTO dto) {

		Traveller traveller = travellerRepo.findByIdAndIsActiveTrue(travellerId)
				.orElseThrow(() -> new ResourceNotFoundException("Traveller not found"));

		traveller.setTravellerName(dto.getTravellerName());

		traveller.setAge(dto.getAge());

		traveller.setGender(dto.getGender());

		Traveller updatedTraveller = travellerRepo.save(traveller);

		TravellerResponseDTO response = mapper.map(updatedTraveller, TravellerResponseDTO.class);

		response.setBookingId(updatedTraveller.getBooking().getId());

		return response;
	}

	@Override
	public String deleteTraveller(Long travellerId) {

		Traveller traveller = travellerRepo.findByIdAndIsActiveTrue(travellerId)
				.orElseThrow(() -> new ResourceNotFoundException("Traveller not found"));

		traveller.setIsActive(false);

		travellerRepo.save(traveller);

		return "Traveller Deleted Successfully";
	}
}