package com.letschillbeauty.service;

import com.letschillbeauty.dto.ReviewDto;
import com.letschillbeauty.entity.Booking;
import com.letschillbeauty.entity.Review;
import com.letschillbeauty.entity.Staff;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.enums.BookingStatus;
import com.letschillbeauty.exception.BadRequestException;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.repository.BookingRepository;
import com.letschillbeauty.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;

    public ReviewService(ReviewRepository reviewRepository, BookingRepository bookingRepository) {
        this.reviewRepository = reviewRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<ReviewDto> getReviewsByStaff(Long staffId) {
        return reviewRepository.findByStaffIdOrderByCreatedDateDesc(staffId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ReviewDto> getAllReviews() {
        return reviewRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Review", "id", reviewId));
        reviewRepository.delete(review);
    }

    public Double getAverageRatingForStaff(Long staffId) {
        Double avg = reviewRepository.findAverageRatingByStaffId(staffId);
        return avg != null ? avg : 0.0;
    }

    @Transactional
    public ReviewDto createReview(User customer, Long bookingId, Integer rating, String comment) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", bookingId));

        if (!booking.getCustomer().getId().equals(customer.getId())) {
            throw new BadRequestException("You can only review your own bookings");
        }

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new BadRequestException("You can only review completed bookings");
        }

        if (reviewRepository.findByBookingId(bookingId).isPresent()) {
            throw new BadRequestException("This booking has already been reviewed");
        }

        if (rating < 1 || rating > 5) {
            throw new BadRequestException("Rating must be between 1 and 5");
        }

        Review review = Review.builder()
                .booking(booking)
                .customer(customer)
                .staff(booking.getStaff())
                .rating(rating)
                .comment(comment)
                .build();

        review = reviewRepository.save(review);
        return toDto(review);
    }

    private ReviewDto toDto(Review review) {
        ReviewDto dto = new ReviewDto();
        dto.setId(review.getId());
        dto.setBookingId(review.getBooking().getId());
        dto.setCustomerId(review.getCustomer().getId());
        dto.setCustomerName(review.getCustomer().getFirstName() + " " + review.getCustomer().getLastName());
        dto.setStaffId(review.getStaff().getId());
        dto.setStaffName(review.getStaff().getName());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setCreatedDate(review.getCreatedDate());
        return dto;
    }
}
