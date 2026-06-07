package com.tbs.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentResponseDTO {

	private Long paymentId;

	private String transactionId;

	private Double amount;

	private String paymentMode;

	private String paymentStatus;

	private Long bookingId;
}
