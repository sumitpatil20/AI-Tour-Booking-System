package com.tbs.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.BookingRequestDTO;
import com.tbs.dto.BookingResponseDTO;
import com.tbs.entities.Booking;
import com.tbs.entities.TourPackage;
import com.tbs.entities.User;
import com.tbs.enums.BookingStatus;
import com.tbs.enums.PackageStatus;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.BookingRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.repository.UserRepository;
import com.tbs.service.BookingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

	private final BookingRepository bookingRepo;

	private final TourPackageRepository packageRepo;

	private final UserRepository userRepo;

	private final ModelMapper mapper;

	@Override
	public BookingResponseDTO createBooking(Long customerId, BookingRequestDTO dto) {

		User customer = userRepo.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		TourPackage tourPackage = packageRepo
				.findByIdAndStatusAndIsActiveTrue(dto.getPackageId(), PackageStatus.APPROVED)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		if (dto.getTravellers() > tourPackage.getAvailableSeats()) {

			throw new RuntimeException("Seats not available");
		}

		Booking booking = new Booking();

		booking.setBookingNo("BK" + System.currentTimeMillis());

		booking.setBookingDate(LocalDate.now());

		booking.setTravellers(dto.getTravellers());

		booking.setTotalAmount(dto.getTravellers() * tourPackage.getPrice());

		booking.setStatus(BookingStatus.PENDING);

		booking.setCustomer(customer);

		booking.setTourPackage(tourPackage);

		tourPackage.setAvailableSeats(tourPackage.getAvailableSeats() - dto.getTravellers());

		packageRepo.save(tourPackage);

		Booking savedBooking = bookingRepo.save(booking);

		return mapToResponse(savedBooking);
	}

	@Override
	public List<BookingResponseDTO> getCustomerBookings(Long customerId) {

		User customer = userRepo.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		return bookingRepo.findByCustomerAndIsActiveTrue(customer).stream().map(this::mapToResponse).toList();
	}

	@Override
	public BookingResponseDTO getBookingDetails(Long bookingId) {

		Booking booking = bookingRepo.findByIdAndIsActiveTrue(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

		return mapToResponse(booking);
	}

	@Override
	public String cancelBooking(Long bookingId) {

		Booking booking = bookingRepo.findByIdAndIsActiveTrue(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

		if (booking.getStatus() == BookingStatus.CANCELLED) {

			return "Booking already cancelled";
		}

		TourPackage tourPackage = booking.getTourPackage();

		tourPackage.setAvailableSeats(tourPackage.getAvailableSeats() + booking.getTravellers());

		packageRepo.save(tourPackage);

		booking.setStatus(BookingStatus.CANCELLED);

		bookingRepo.save(booking);

		return "Booking Cancelled Successfully";
	}
	private BookingResponseDTO mapToResponse(Booking booking) {

		BookingResponseDTO dto = new BookingResponseDTO();

		dto.setBookingId(booking.getId());

		dto.setBookingNo(booking.getBookingNo());

		dto.setCustomerName(booking.getCustomer().getFullName());

		dto.setPackageName(booking.getTourPackage().getPackageName());

		dto.setTravellers(booking.getTravellers());

		dto.setTotalAmount(booking.getTotalAmount());

		dto.setStatus(booking.getStatus());

		return dto;
	}
	@Override
	public List<BookingResponseDTO>
	        getBookingsForPlanner(Long plannerId) {

	    return bookingRepo
	            .findBookingsByPlannerId(plannerId)
	            .stream()
	            .map(this::convertToDto)
	            .toList();
	}
	private BookingResponseDTO convertToDto(
	        Booking booking) {

	    BookingResponseDTO dto =
	            new BookingResponseDTO();

	    dto.setBookingId(
	            booking.getId());

	    dto.setBookingNo(
	            booking.getBookingNo());

	    dto.setPackageName(
	            booking.getTourPackage()
	                   .getPackageName());

	    dto.setCustomerName(
	            booking.getCustomer()
	                   .getFullName());

	    dto.setTravellers(
	            booking.getTravellers());

	    dto.setTotalAmount(
	            booking.getTotalAmount());

	    dto.setStatus(
	            booking.getStatus());

	    return dto;
	}
	
}