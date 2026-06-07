package com.tbs.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tbs.dto.PaymentRequestDTO;
import com.tbs.dto.PaymentResponseDTO;
import com.tbs.service.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;

	@PostMapping("/payments")
	public ResponseEntity<PaymentResponseDTO> makePayment(@RequestBody @Valid PaymentRequestDTO dto) {

		return new ResponseEntity<>(paymentService.makePayment(dto), HttpStatus.CREATED);
	}

	@GetMapping("/payments/booking/{bookingId}")
	public ResponseEntity<PaymentResponseDTO> getPaymentByBooking(@PathVariable Long bookingId) {

		return ResponseEntity.ok(paymentService.getPaymentByBooking(bookingId));
	}
}