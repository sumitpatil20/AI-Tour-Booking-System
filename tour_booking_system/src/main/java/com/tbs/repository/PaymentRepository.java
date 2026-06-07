package com.tbs.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.tbs.entities.Booking;
import com.tbs.entities.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

	Optional<Payment> findByBookingAndIsActiveTrue(Booking booking);

	Optional<Payment> findByBookingIdAndIsActiveTrue(Long bookingId);

	@Query("""
			select coalesce(sum(p.amount),0)
			from Payment p
			where p.isActive=true
			and p.paymentStatus='SUCCESS'
			""")
	Double getTotalRevenue();
}
