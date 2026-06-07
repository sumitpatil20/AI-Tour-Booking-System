package com.tbs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tbs.entities.TourPackage;
import com.tbs.entities.User;
import com.tbs.entities.Wishlist;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

	List<Wishlist> findByCustomerAndIsActiveTrue(User customer);

	Optional<Wishlist> findByCustomerAndTourPackageAndIsActiveTrue(User customer, TourPackage tourPackage);

	Optional<Wishlist> findByIdAndIsActiveTrue(Long wishlistId);
}
