package com.tbs.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="hotels")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true , exclude= {})
public class Hotel extends BaseEntity {

	@Column(name="hotel_name",nullable=false)
	private String hotelName;

	private String location;

	private Double rating;

	private String description;
}
