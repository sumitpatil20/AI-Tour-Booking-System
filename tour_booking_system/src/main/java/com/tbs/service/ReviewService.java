package com.tbs.service;

import java.util.List;

import com.tbs.dto.ReviewRequestDTO;
import com.tbs.dto.ReviewResponseDTO;

public interface ReviewService {

	ReviewResponseDTO addReview(Long customerId, ReviewRequestDTO dto);

	List<ReviewResponseDTO> getReviewsByPackage(Long packageId);

	String deleteReview(Long reviewId);
}
