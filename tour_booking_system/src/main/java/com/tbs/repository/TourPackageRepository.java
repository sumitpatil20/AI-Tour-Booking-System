package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.Destination;
import com.tbs.entities.TourPackage;
import com.tbs.entities.User;
import com.tbs.enums.PackageStatus;

@Repository
public interface TourPackageRepository extends JpaRepository<TourPackage, Long> {
	List<TourPackage> findByIsActiveTrue();

	Optional<TourPackage> findByIdAndIsActiveTrue(Long id);

	List<TourPackage> findByPlannerAndIsActiveTrue(User planner);

	List<TourPackage> findByStatusAndIsActiveTrue(PackageStatus status);

	Long countByIsActiveTrue();

	Long countByStatus(PackageStatus status);

	Long countByStatusAndIsActiveTrue(PackageStatus status);

	Optional<TourPackage> findByIdAndStatusAndIsActiveTrue(Long id, PackageStatus status);

	Long countByPlannerAndIsActiveTrue(User planner);

	Long countByPlannerAndStatusAndIsActiveTrue(User planner, PackageStatus status);

	List<TourPackage> findByDestinationAndStatusAndIsActiveTrue(Destination destination, PackageStatus status);

	List<TourPackage> findByPriceLessThanEqualAndStatusAndIsActiveTrue(Double price, PackageStatus status);

	List<TourPackage> findByDurationDaysAndStatusAndIsActiveTrue(Integer durationDays, PackageStatus status);

	List<TourPackage> findByPackageNameContainingIgnoreCaseAndStatusAndIsActiveTrue(String keyword,
			PackageStatus status);
}
