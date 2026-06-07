package com.tbs.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="travellers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Traveller extends BaseEntity{
	
	@Column(name="traveller_name")
	private String travellerName;

	private Integer age;

	private String gender;
	
	@ManyToOne
	@JoinColumn(name="booking_id")
	private Booking booking;
}

