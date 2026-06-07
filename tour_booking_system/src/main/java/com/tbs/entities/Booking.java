package com.tbs.entities;

import java.time.LocalDate;

import com.tbs.enums.BookingStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends BaseEntity{

	@Column(name="booking_no" , nullable=false ,unique = true)
	private String bookingNo;

	@Column(name="booking_date")
	private LocalDate bookingDate;

	
	private Integer travellers;

	@Column(name="total_amount")
	private Double totalAmount;

	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private User customer;

	@ManyToOne
	@JoinColumn(name="tour_package_id")
	private TourPackage tourPackage;
}
