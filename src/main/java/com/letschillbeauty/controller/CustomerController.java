package com.letschillbeauty.controller;

import com.letschillbeauty.dto.BookingRequest;
import com.letschillbeauty.dto.BookingResponse;
import com.letschillbeauty.dto.PagedResponse;
import com.letschillbeauty.dto.ReviewDto;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.service.BookingService;
import com.letschillbeauty.service.ReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/customer")
@Tag(name = "Customer", description = "Customer endpoints")
@SecurityRequirement(name = "bearerAuth")
public class CustomerController {

    private final BookingService bookingService;
    private final ReviewService reviewService;

    public CustomerController(BookingService bookingService, ReviewService reviewService) {
        this.bookingService = bookingService;
        this.reviewService = reviewService;
    }

    @PostMapping("/bookings")
    @Operation(summary = "Create a new booking")
    public ResponseEntity<BookingResponse> createBooking(
            @AuthenticationPrincipal User customer,
            @Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(customer, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/bookings")
    @Operation(summary = "Get my bookings")
    public ResponseEntity<PagedResponse<BookingResponse>> getMyBookings(
            @AuthenticationPrincipal User customer,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(bookingService.getMyBookings(customer, page, size));
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    @Operation(summary = "Cancel a booking")
    public ResponseEntity<BookingResponse> cancelBooking(
            @AuthenticationPrincipal User customer,
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.cancelBooking(bookingId, customer));
    }

    @PostMapping("/bookings/{bookingId}/review")
    @Operation(summary = "Review a completed booking")
    public ResponseEntity<ReviewDto> createReview(
            @AuthenticationPrincipal User customer,
            @PathVariable Long bookingId,
            @RequestBody Map<String, Object> body) {
        Integer rating = (Integer) body.get("rating");
        String comment = (String) body.get("comment");
        return new ResponseEntity<>(
                reviewService.createReview(customer, bookingId, rating, comment),
                HttpStatus.CREATED);
    }

    @GetMapping("/profile")
    @Operation(summary = "Get current user profile")
    public ResponseEntity<User> getProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(user);
    }
}
