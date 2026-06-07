package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.Review;
import com.tbs.entities.TourPackage;
import com.tbs.entities.User;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
	List<Review> findByTourPackageAndIsActiveTrue(TourPackage tourPackage);

	Optional<Review> findByIdAndIsActiveTrue(Long reviewId);

	boolean existsByCustomerAndTourPackageAndIsActiveTrue(User customer, TourPackage tourPackage);
}
