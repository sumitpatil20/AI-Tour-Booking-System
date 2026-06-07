package com.tbs.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tbs.dto.ReviewRequestDTO;
import com.tbs.dto.ReviewResponseDTO;
import com.tbs.entities.Review;
import com.tbs.entities.TourPackage;
import com.tbs.entities.User;
import com.tbs.exceptions.ResourceNotFoundException;
import com.tbs.repository.ReviewRepository;
import com.tbs.repository.TourPackageRepository;
import com.tbs.repository.UserRepository;
import com.tbs.service.ReviewService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewServiceImpl implements ReviewService {

	private final ReviewRepository reviewRepo;
	private final UserRepository userRepo;
	private final TourPackageRepository packageRepo;

	@Override
	public ReviewResponseDTO addReview(Long customerId, ReviewRequestDTO dto) {

		User customer = userRepo.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(dto.getPackageId())
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		if (reviewRepo.existsByCustomerAndTourPackageAndIsActiveTrue(customer, tourPackage)) {

			throw new RuntimeException("You have already reviewed this package");
		}

		Review review = new Review();

		review.setRating(dto.getRating());

		review.setReviewText(dto.getReviewText());

		review.setCustomer(customer);

		review.setTourPackage(tourPackage);

		Review savedReview = reviewRepo.save(review);

		return mapToResponse(savedReview);
	}

	@Override
	public List<ReviewResponseDTO> getReviewsByPackage(Long packageId) {

		TourPackage tourPackage = packageRepo.findByIdAndIsActiveTrue(packageId)
				.orElseThrow(() -> new ResourceNotFoundException("Package not found"));

		return reviewRepo.findByTourPackageAndIsActiveTrue(tourPackage).stream().map(this::mapToResponse).toList();
	}

	@Override
	public String deleteReview(Long reviewId) {

		Review review = reviewRepo.findByIdAndIsActiveTrue(reviewId)
				.orElseThrow(() -> new ResourceNotFoundException("Review not found"));

		review.setIsActive(false);

		reviewRepo.save(review);

		return "Review Deleted Successfully";
	}

	private ReviewResponseDTO mapToResponse(Review review) {

		ReviewResponseDTO dto = new ReviewResponseDTO();

		dto.setReviewId(review.getId());

		dto.setRating(review.getRating());

		dto.setReviewText(review.getReviewText());

		dto.setCustomerName(review.getCustomer().getFullName());

		dto.setPackageId(review.getTourPackage().getId());

		dto.setPackageName(review.getTourPackage().getPackageName());

		return dto;
	}
}