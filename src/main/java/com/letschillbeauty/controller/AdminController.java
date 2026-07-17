package com.letschillbeauty.controller;

import com.letschillbeauty.dto.*;
import com.letschillbeauty.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin", description = "Admin endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    private final CustomerService customerService;
    private final BookingService bookingService;
    private final BranchService branchService;
    private final ServiceService serviceService;
    private final StaffService staffService;
    private final ScheduleService scheduleService;
    private final NoteService noteService;
    private final AnalyticsService analyticsService;
    private final ReviewService reviewService;

    public AdminController(CustomerService customerService, BookingService bookingService,
                           BranchService branchService, ServiceService serviceService,
                           StaffService staffService, ScheduleService scheduleService,
                           NoteService noteService, AnalyticsService analyticsService,
                           ReviewService reviewService) {
        this.customerService = customerService;
        this.bookingService = bookingService;
        this.branchService = branchService;
        this.serviceService = serviceService;
        this.staffService = staffService;
        this.scheduleService = scheduleService;
        this.noteService = noteService;
        this.analyticsService = analyticsService;
        this.reviewService = reviewService;
    }

    // -- Customers --

    @GetMapping("/customers")
    @Operation(summary = "Get all customers, optionally filtered by status")
    public ResponseEntity<PagedResponse<UserDto>> getCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size,
            @RequestParam(required = false) String accountStatus) {
        return ResponseEntity.ok(customerService.getCustomers(page, size, accountStatus));
    }

    @GetMapping("/customers/pending")
    @Operation(summary = "Get pending customers")
    public ResponseEntity<List<UserDto>> getPendingCustomers() {
        return ResponseEntity.ok(customerService.getPendingCustomers());
    }

    @PutMapping("/customers/{id}/approve")
    @Operation(summary = "Approve a customer")
    public ResponseEntity<UserDto> approveCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.approveCustomer(id));
    }

    @PutMapping("/customers/{id}/reject")
    @Operation(summary = "Reject a customer")
    public ResponseEntity<UserDto> rejectCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.rejectCustomer(id));
    }

    // -- Bookings --

    @GetMapping("/bookings")
    @Operation(summary = "Get all bookings")
    public ResponseEntity<PagedResponse<BookingResponse>> getAllBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(bookingService.getAllBookings(page, size));
    }

    @GetMapping("/bookings/{id}")
    @Operation(summary = "Get booking by ID")
    public ResponseEntity<BookingResponse> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @PutMapping("/bookings/{id}/complete")
    @Operation(summary = "Mark booking as completed")
    public ResponseEntity<BookingResponse> completeBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.completeBooking(id));
    }

    @GetMapping("/customers/{customerId}/bookings")
    @Operation(summary = "Get booking history for a customer")
    public ResponseEntity<List<BookingResponse>> getCustomerBookings(@PathVariable Long customerId) {
        return ResponseEntity.ok(bookingService.getBookingsByCustomerId(customerId));
    }

    // -- Branches --

    @GetMapping("/branches")
    @Operation(summary = "Get all branches")
    public ResponseEntity<List<BranchDto>> getAllBranches() {
        return ResponseEntity.ok(branchService.getAllBranches());
    }

    @GetMapping("/branches/{id}")
    @Operation(summary = "Get branch by ID")
    public ResponseEntity<BranchDto> getBranch(@PathVariable Long id) {
        return ResponseEntity.ok(branchService.getBranchById(id));
    }

    @PostMapping("/branches")
    @Operation(summary = "Create a branch")
    public ResponseEntity<BranchDto> createBranch(@RequestBody BranchDto dto) {
        return new ResponseEntity<>(branchService.createBranch(dto), HttpStatus.CREATED);
    }

    @PutMapping("/branches/{id}")
    @Operation(summary = "Update a branch")
    public ResponseEntity<BranchDto> updateBranch(@PathVariable Long id, @RequestBody BranchDto dto) {
        return ResponseEntity.ok(branchService.updateBranch(id, dto));
    }

    @DeleteMapping("/branches/{id}")
    @Operation(summary = "Soft-delete a branch")
    public ResponseEntity<Void> deleteBranch(@PathVariable Long id) {
        branchService.deleteBranch(id);
        return ResponseEntity.noContent().build();
    }

    // -- Services --

    @GetMapping("/branches/{branchId}/services")
    @Operation(summary = "Get services for a branch")
    public ResponseEntity<List<ServiceDto>> getServices(@PathVariable Long branchId) {
        return ResponseEntity.ok(serviceService.getServicesByBranch(branchId));
    }

    @GetMapping("/services")
    @Operation(summary = "Get all active services")
    public ResponseEntity<List<ServiceDto>> getAllServices() {
        return ResponseEntity.ok(serviceService.getAllActiveServices());
    }

    @PostMapping("/services")
    @Operation(summary = "Create a service")
    public ResponseEntity<ServiceDto> createService(@RequestBody ServiceDto dto) {
        return new ResponseEntity<>(serviceService.createService(dto), HttpStatus.CREATED);
    }

    @PutMapping("/services/{id}")
    @Operation(summary = "Update a service")
    public ResponseEntity<ServiceDto> updateService(@PathVariable Long id, @RequestBody ServiceDto dto) {
        return ResponseEntity.ok(serviceService.updateService(id, dto));
    }

    @DeleteMapping("/services/{id}")
    @Operation(summary = "Soft-delete a service")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        serviceService.deleteService(id);
        return ResponseEntity.noContent().build();
    }

    // -- Staff --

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

    @PostMapping("/staff")
    @Operation(summary = "Create a staff member")
    public ResponseEntity<StaffDto> createStaff(@RequestBody StaffDto dto) {
        return new ResponseEntity<>(staffService.createStaff(dto), HttpStatus.CREATED);
    }

    @PutMapping("/staff/{id}")
    @Operation(summary = "Update a staff member")
    public ResponseEntity<StaffDto> updateStaff(@PathVariable Long id, @RequestBody StaffDto dto) {
        return ResponseEntity.ok(staffService.updateStaff(id, dto));
    }

    @DeleteMapping("/staff/{id}")
    @Operation(summary = "Soft-delete a staff member")
    public ResponseEntity<Void> deleteStaff(@PathVariable Long id) {
        staffService.deleteStaff(id);
        return ResponseEntity.noContent().build();
    }

    // -- Schedule --

    @GetMapping("/branches/{branchId}/schedule")
    @Operation(summary = "Get schedule for a branch")
    public ResponseEntity<List<ScheduleDto>> getBranchSchedule(@PathVariable Long branchId) {
        return ResponseEntity.ok(scheduleService.getScheduleByBranch(branchId));
    }

    @GetMapping("/schedule")
    @Operation(summary = "Get all schedule settings, optionally filtered by branch")
    public ResponseEntity<List<ScheduleDto>> getAllSchedule(@RequestParam(required = false) Long branchId) {
        if (branchId != null) {
            return ResponseEntity.ok(scheduleService.getScheduleByBranch(branchId));
        }
        return ResponseEntity.ok(scheduleService.getAllSchedule());
    }

    @PostMapping("/schedule")
    @Operation(summary = "Create a schedule entry")
    public ResponseEntity<ScheduleDto> createSchedule(@RequestBody ScheduleDto dto) {
        return new ResponseEntity<>(scheduleService.createOrUpdateSchedule(dto), HttpStatus.CREATED);
    }

    @PutMapping("/schedule/{id}")
    @Operation(summary = "Update a schedule entry")
    public ResponseEntity<ScheduleDto> updateSchedule(@PathVariable Long id, @RequestBody ScheduleDto dto) {
        return ResponseEntity.ok(scheduleService.updateSchedule(id, dto));
    }

    @DeleteMapping("/schedule/{id}")
    @Operation(summary = "Delete a schedule entry")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }

    // -- Customer Notes --

    @GetMapping("/customers/{customerId}/notes")
    @Operation(summary = "Get notes for a customer")
    public ResponseEntity<List<CustomerNoteDto>> getCustomerNotes(@PathVariable Long customerId) {
        return ResponseEntity.ok(noteService.getNotesForCustomer(customerId));
    }

    @PostMapping("/customers/{customerId}/notes")
    @Operation(summary = "Add a note to a customer")
    public ResponseEntity<CustomerNoteDto> addNote(
            @PathVariable Long customerId,
            @RequestBody AddNoteRequest request) {
        return new ResponseEntity<>(
                noteService.createNote(customerId, request.getStaffId(), request.getContent()),
                HttpStatus.CREATED);
    }

    @DeleteMapping("/notes/{id}")
    @Operation(summary = "Delete a note")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.noContent().build();
    }

    // -- Analytics --

    @GetMapping("/analytics/dashboard")
    @Operation(summary = "Get dashboard statistics")
    public ResponseEntity<AnalyticsService.DashboardStats> getDashboardStats() {
        return ResponseEntity.ok(analyticsService.getDashboardStats());
    }

    @GetMapping("/analytics/revenue")
    @Operation(summary = "Get monthly revenue for a year")
    public ResponseEntity<java.util.List<AnalyticsService.RevenueData>> getRevenue(
            @RequestParam(defaultValue = "2026") int year) {
        return ResponseEntity.ok(analyticsService.getMonthlyRevenue(year));
    }

    // -- Reviews --

    @GetMapping("/reviews")
    @Operation(summary = "Get all reviews")
    public ResponseEntity<List<ReviewDto>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }

    // -- Internal DTO for notes --

    public static class AddNoteRequest {
        private Long staffId;
        private String content;

        public AddNoteRequest() {}

        public AddNoteRequest(Long staffId, String content) {
            this.staffId = staffId;
            this.content = content;
        }

        public Long getStaffId() { return staffId; }
        public void setStaffId(Long staffId) { this.staffId = staffId; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }
}
