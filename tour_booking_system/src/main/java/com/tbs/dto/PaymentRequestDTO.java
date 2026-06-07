package com.tbs.dto;

import com.tbs.enums.PaymentMode;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDTO {

	private Long bookingId;

	private PaymentMode paymentMode;
}
