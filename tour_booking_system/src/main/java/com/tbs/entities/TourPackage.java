package com.tbs.entities;

import java.time.LocalDate;
import java.util.List;

import com.tbs.enums.PackageStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "tour_packages")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true, exclude = { "planner", "destination", "images", "itinerary", "bookings", "reviews" })
public class TourPackage extends BaseEntity {

	@Column(name = "package_name", nullable = false)
	private String packageName;

	private String description;

	@Column(name = "duration_days", nullable = false)
	private Integer durationDays;

	@Column(nullable = false)
	private Double price;

	@Column(name = "total_seats", nullable = false)
	private Integer totalSeats;

	@Column(name = "available_seats", nullable = false)
	private Integer availableSeats;

	@Column(name = "start_date")
	private LocalDate startDate;

	@Column(name = "end_date")
	private LocalDate endDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PackageStatus status;

	@ManyToOne
	@JoinColumn(name = "planner_id")
	private User planner;

	@ManyToOne
	@JoinColumn(name = "destination_id")
	private Destination destination;

	@OneToMany(mappedBy = "tourPackage", fetch = FetchType.LAZY)
	private List<PackageImage> images;

	@OneToMany(mappedBy = "tourPackage", fetch = FetchType.LAZY)
	private List<PackageItinerary> itinerary;

	@OneToMany(mappedBy = "tourPackage", fetch = FetchType.LAZY)
	private List<Booking> bookings;

	@OneToMany(mappedBy = "tourPackage", fetch = FetchType.LAZY)
	private List<Review> reviews;

	@OneToMany(mappedBy = "tourPackage", fetch = FetchType.LAZY)
	private List<PackageHotel> packageHotels;
}
