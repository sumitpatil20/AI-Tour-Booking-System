package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.Destination;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {

	List<Destination> findByIsActiveTrue();

	Optional<Destination> findByIdAndIsActiveTrue(Long id);

	boolean existsByDestinationNameIgnoreCase(String destinationName);
	
	
}
