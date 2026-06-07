package com.tbs.service;

import com.tbs.dto.PaymentRequestDTO;
import com.tbs.dto.PaymentResponseDTO;

public interface PaymentService {
	PaymentResponseDTO makePayment(PaymentRequestDTO dto);

	PaymentResponseDTO getPaymentByBooking(Long bookingId);
}
