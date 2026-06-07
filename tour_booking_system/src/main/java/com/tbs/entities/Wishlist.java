package com.tbs.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="wishlist")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Wishlist extends BaseEntity {
	
	@ManyToOne
	@JoinColumn(name="customer_id" , unique = true)
	private User customer;

	@ManyToOne
	@JoinColumn(name="tour_package_id", unique = true)
	private TourPackage tourPackage;

}
