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
import lombok.ToString;

@Entity
@Table(name="package_itinerary")
@AttributeOverride(name="id",column=@Column(name="package_itinerary_id"))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true , exclude= {"tourPackage"})
public class PackageItinerary extends BaseEntity{
	
	@Column(name="day_no" , nullable = false)
	private Integer dayNo;

	@Column(length=255 , nullable=false)
	private String title;

	private String description;
	
	@ManyToOne
	@JoinColumn(name="tour_package_id")
	private TourPackage tourPackage;
}
