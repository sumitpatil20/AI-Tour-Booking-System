package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tbs.entities.Booking;
import com.tbs.entities.User;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
	List<Booking> findByCustomerAndIsActiveTrue(User customer);

	Optional<Booking> findByIdAndIsActiveTrue(Long bookingId);

	boolean existsByBookingNo(String bookingNo);

	Long countByIsActiveTrue();

	@Query("""
			select count(b)
			from Booking b
			where b.isActive=true
			and b.tourPackage.planner = :planner
			""")
	Long countBookingsByPlanner(User planner);

	@Query("""
			select b
			from Booking b
			where b.tourPackage.planner.id = :plannerId
			and b.isActive = true
			""")
	List<Booking> findBookingsByPlannerId(@Param("plannerId") Long plannerId);
}
