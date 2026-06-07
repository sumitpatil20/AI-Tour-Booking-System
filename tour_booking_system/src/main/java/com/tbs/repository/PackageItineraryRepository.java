package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.PackageItinerary;
import com.tbs.entities.TourPackage;

@Repository
public interface PackageItineraryRepository extends JpaRepository<PackageItinerary, Long> {
	Optional<PackageItinerary> findByIdAndIsActiveTrue(Long itineraryId);

	List<PackageItinerary> findByTourPackageAndIsActiveTrue(TourPackage tourPackage);

	Optional<PackageItinerary> findByTourPackageIdAndDayNo(Long packageId, Integer dayNo);
}
