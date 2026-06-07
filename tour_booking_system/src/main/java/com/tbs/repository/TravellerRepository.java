package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.Booking;
import com.tbs.entities.Traveller;

@Repository
public interface TravellerRepository extends JpaRepository<Traveller, Long> {
	List<Traveller> findByBookingAndIsActiveTrue(Booking booking);

	Optional<Traveller> findByIdAndIsActiveTrue(Long travellerId);
}
