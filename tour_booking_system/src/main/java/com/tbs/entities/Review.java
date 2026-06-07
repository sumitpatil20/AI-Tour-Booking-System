package com.tbs.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="reviews")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Review extends BaseEntity {

	@Min(1)
	@Max(5)
	private Integer rating;

	@Column(name="review_text")
	private String reviewText;
	
	@ManyToOne
	@JoinColumn(name="customer_id")
	private User customer;

	@ManyToOne
	@JoinColumn(name="tour_package_id")
	private TourPackage tourPackage;
}
