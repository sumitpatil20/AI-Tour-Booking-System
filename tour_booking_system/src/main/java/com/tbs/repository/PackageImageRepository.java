package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.PackageImage;
import com.tbs.entities.TourPackage;

@Repository
public interface PackageImageRepository extends JpaRepository<PackageImage, Long> {
	List<PackageImage> findByTourPackageAndIsActiveTrue(TourPackage tourPackage);

	Optional<PackageImage> findByIdAndIsActiveTrue(Long id);

}
