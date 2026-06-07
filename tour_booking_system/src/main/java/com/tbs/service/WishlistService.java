package com.tbs.service;

import java.util.List;

import com.tbs.dto.WishlistResponseDTO;

public interface WishlistService {

	WishlistResponseDTO addToWishlist(Long customerId, Long packageId);

	List<WishlistResponseDTO> getWishlist(Long customerId);

	String removeFromWishlist(Long wishlistId);
}
