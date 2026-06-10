package com.tbs.service;

import java.util.List;

import com.tbs.dto.BookingRequestDTO;
import com.tbs.dto.BookingResponseDTO;

public interface BookingService {

	BookingResponseDTO createBooking(Long customerId, BookingRequestDTO dto);

	List<BookingResponseDTO> getCustomerBookings(Long customerId);

	BookingResponseDTO getBookingDetails(Long bookingId);

	String cancelBooking(Long bookingId);
	
	List<BookingResponseDTO> getBookingsForPlanner(Long plannerId);
}
