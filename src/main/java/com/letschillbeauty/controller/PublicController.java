package com.letschillbeauty.controller;

import com.letschillbeauty.dto.BranchDto;
import com.letschillbeauty.dto.ReviewDto;
import com.letschillbeauty.dto.ScheduleDto;
import com.letschillbeauty.dto.ServiceDto;
import com.letschillbeauty.dto.StaffDto;
import com.letschillbeauty.service.BranchService;
import com.letschillbeauty.service.ReviewService;
import com.letschillbeauty.service.ServiceService;
import com.letschillbeauty.service.StaffService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/public")
@Tag(name = "Public", description = "Public endpoints (no auth required)")
public class PublicController {

    private final BranchService branchService;
    private final ServiceService serviceService;
    private final StaffService staffService;
    private final ReviewService reviewService;
    private final com.letschillbeauty.service.ScheduleService scheduleService;

    public PublicController(BranchService branchService, ServiceService serviceService,
                            StaffService staffService, ReviewService reviewService,
                            com.letschillbeauty.service.ScheduleService scheduleService) {
        this.branchService = branchService;
        this.serviceService = serviceService;
        this.staffService = staffService;
        this.reviewService = reviewService;
        this.scheduleService = scheduleService;
    }

    @GetMapping("/branches")
    @Operation(summary = "Get all active branches")
    public ResponseEntity<List<BranchDto>> getBranches() {
        return ResponseEntity.ok(branchService.getAllBranches());
    }

    @GetMapping("/branches/{id}")
    @Operation(summary = "Get branch by ID")
    public ResponseEntity<BranchDto> getBranch(@PathVariable Long id) {
        return ResponseEntity.ok(branchService.getBranchById(id));
    }

    @GetMapping("/branches/{branchId}/services")
    @Operation(summary = "Get services for a branch")
    public ResponseEntity<List<ServiceDto>> getServices(
            @PathVariable Long branchId,
            @RequestParam(required = false) String category) {
        if (category != null && !category.isEmpty()) {
            return ResponseEntity.ok(serviceService.getServicesByBranchAndCategory(branchId, category));
        }
        return ResponseEntity.ok(serviceService.getServicesByBranch(branchId));
    }

    @GetMapping("/branches/{branchId}/staff")
    @Operation(summary = "Get staff for a branch")
    public ResponseEntity<List<StaffDto>> getStaff(@PathVariable Long branchId) {
        return ResponseEntity.ok(staffService.getStaffByBranch(branchId));
    }

    @GetMapping("/staff")
    @Operation(summary = "Get all active staff")
    public ResponseEntity<List<StaffDto>> getAllStaff() {
        return ResponseEntity.ok(staffService.getAllActiveStaff());
    }

    @GetMapping("/staff/{id}")
    @Operation(summary = "Get staff member by ID")
    public ResponseEntity<StaffDto> getStaffById(@PathVariable Long id) {
        return ResponseEntity.ok(staffService.getStaffById(id));
    }

    @GetMapping("/services")
    @Operation(summary = "Get all active services")
    public ResponseEntity<List<ServiceDto>> getAllServices() {
        return ResponseEntity.ok(serviceService.getAllActiveServices());
    }

    @GetMapping("/services/{id}")
    @Operation(summary = "Get service by ID")
    public ResponseEntity<ServiceDto> getService(@PathVariable Long id) {
        return ResponseEntity.ok(serviceService.getServiceById(id));
    }

    @GetMapping("/staff/{staffId}/reviews")
    @Operation(summary = "Get reviews for a staff member")
    public ResponseEntity<List<ReviewDto>> getStaffReviews(@PathVariable Long staffId) {
        return ResponseEntity.ok(reviewService.getReviewsByStaff(staffId));
    }

    @GetMapping("/branches/{branchId}/schedule")
    @Operation(summary = "Get schedule for a branch")
    public ResponseEntity<List<ScheduleDto>> getBranchSchedule(@PathVariable Long branchId) {
        return ResponseEntity.ok(scheduleService.getScheduleByBranch(branchId));
    }

    @GetMapping("/staff/{staffId}/rating")
    @Operation(summary = "Get average rating for a staff member")
    public ResponseEntity<Map<String, Object>> getStaffRating(@PathVariable Long staffId) {
        double avg = reviewService.getAverageRatingForStaff(staffId);
        return ResponseEntity.ok(Map.of("staffId", staffId, "averageRating", avg));
    }
}
