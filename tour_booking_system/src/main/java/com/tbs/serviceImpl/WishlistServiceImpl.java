package com.tbs.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.WishlistResponseDTO;
import com.tbs.entities.TourPackage;
import com.tbs.entities.User;
import com.tbs.entities.Wishlist;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.TourPackageRepository;
import com.tbs.repository.UserRepository;
import com.tbs.repository.WishlistRepository;
import com.tbs.service.WishlistService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class WishlistServiceImpl implements WishlistService {

	private final WishlistRepository wishlistRepo;

	private final UserRepository userRepo;

	private final TourPackageRepository packageRepo;

	@Override
	public WishlistResponseDTO addToWishlist(Long customerId, Long packageId) {

		User customer = userRepo.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		if (wishlistRepo.findByCustomerAndTourPackageAndIsActiveTrue(customer, tourPackage).isPresent()) {

			throw new RuntimeException("Package already added in wishlist");
		}

		Wishlist wishlist = new Wishlist();

		wishlist.setCustomer(customer);

		wishlist.setTourPackage(tourPackage);

		Wishlist savedWishlist = wishlistRepo.save(wishlist);

		return mapToResponse(savedWishlist);
	}

	@Override
	public List<WishlistResponseDTO> getWishlist(Long customerId) {

		User customer = userRepo.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		return wishlistRepo.findByCustomerAndIsActiveTrue(customer).stream().map(this::mapToResponse).toList();
	}

	@Override
	public String removeFromWishlist(Long wishlistId) {

		Wishlist wishlist = wishlistRepo.findByIdAndIsActiveTrue(wishlistId)
				.orElseThrow(() -> new ResourceNotFoundException("Wishlist item not found"));

		wishlist.setIsActive(false);

		wishlistRepo.save(wishlist);

		return "Wishlist Item Removed Successfully";
	}

	private WishlistResponseDTO mapToResponse(Wishlist wishlist) {

		WishlistResponseDTO dto = new WishlistResponseDTO();

		dto.setWishlistId(wishlist.getId());

		dto.setPackageId(wishlist.getTourPackage().getId());

		dto.setPackageName(wishlist.getTourPackage().getPackageName());

		dto.setPrice(wishlist.getTourPackage().getPrice());

		dto.setDestinationName(wishlist.getTourPackage().getDestination().getDestinationName());

		return dto;
	}
}