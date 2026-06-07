package com.tbs.entities;

import jakarta.persistence.AttributeOverride;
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
@Table(name="package_hotels")
@AttributeOverride(name="id",column=@Column(name="package_hotel_id"))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PackageHotel extends BaseEntity {

	@ManyToOne
	@JoinColumn(name="tour_package_id")
	private TourPackage tourPackage;

	@ManyToOne
	@JoinColumn(name="hotel_id")
	private Hotel hotel;
}
