package com.tbs.entities;

import java.util.List;

import com.tbs.enums.Role;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "users")
@AttributeOverride(name = "id", column = @Column(name = "user_id"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true, exclude = { "plannedPackages", "bookings", "reviews", "wishlist" })
public class User extends BaseEntity {

	@Column(name = "full_name", nullable = false)
	private String fullName;

	@Column(unique = true, nullable = false, length = 100)
	private String email;

	@Column(length = 12, unique = true, nullable = false)
	private String mobile;

	@Column(nullable = false, length = 255)
	private String password;

	@Enumerated(EnumType.STRING)
	@Column(name = "user_role", nullable = false)
	private Role userRole;

	@Column(name = "profile_image", length = 500)
	private String profileImage;

	@OneToMany(mappedBy = "planner", fetch = FetchType.LAZY)
	private List<TourPackage> plannedPackages;

	@OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
	private List<Booking> bookings;

	@OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
	private List<Review> reviews;

	@OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
	private List<Wishlist> wishlist;

	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	private List<Notification> notifications;

}
