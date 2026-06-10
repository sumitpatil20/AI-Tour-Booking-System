package com.tbs.dto;

import com.tbs.enums.BookingStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingResponseDTO {

    private Long bookingId;

    private String bookingNo;

    private String packageName;

    private String customerName;

    private Integer travellers;

    private Double totalAmount;

    private BookingStatus status;
    
	private String mobile;

}
