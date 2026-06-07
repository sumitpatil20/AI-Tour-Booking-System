package com.tbs.serviceImpl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.PaymentRequestDTO;
import com.tbs.dto.PaymentResponseDTO;
import com.tbs.entities.Booking;
import com.tbs.entities.Payment;
import com.tbs.enums.BookingStatus;
import com.tbs.enums.PaymentStatus;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.BookingRepository;
import com.tbs.repository.PaymentRepository;
import com.tbs.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepo;

	private final BookingRepository bookingRepo;

	private final ModelMapper mapper;

	@Override
	public PaymentResponseDTO makePayment(PaymentRequestDTO dto) {

		Booking booking = bookingRepo.findByIdAndIsActiveTrue(dto.getBookingId())
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

		if (paymentRepo.findByBookingAndIsActiveTrue(booking).isPresent()) {

			throw new RuntimeException("Payment already exists for booking");
		}

		Payment payment = new Payment();

		payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8));

		payment.setAmount(booking.getTotalAmount());

		payment.setPaymentMode(dto.getPaymentMode());

		payment.setPaymentDate(LocalDateTime.now());

		payment.setPaymentStatus(PaymentStatus.SUCCESS);

		payment.setBooking(booking);

		Payment savedPayment = paymentRepo.save(payment);

		booking.setStatus(BookingStatus.CONFIRMED);

		bookingRepo.save(booking);

		return mapToResponse(savedPayment);
	}

	@Override
	public PaymentResponseDTO getPaymentByBooking(Long bookingId) {

		Payment payment = paymentRepo.findByBookingIdAndIsActiveTrue(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

		return mapToResponse(payment);
	}

	private PaymentResponseDTO mapToResponse(Payment payment) {

		PaymentResponseDTO dto = new PaymentResponseDTO();

		dto.setPaymentId(payment.getId());

		dto.setTransactionId(payment.getTransactionId());

		dto.setAmount(payment.getAmount());

		dto.setPaymentMode(payment.getPaymentMode().name());

		dto.setPaymentStatus(payment.getPaymentStatus().name());

		dto.setBookingId(payment.getBooking().getId());

		return dto;
	}
}