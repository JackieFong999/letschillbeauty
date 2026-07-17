package com.letschillbeauty.service;

import com.letschillbeauty.dto.BookingRequest;
import com.letschillbeauty.dto.BookingResponse;
import com.letschillbeauty.dto.PagedResponse;
import com.letschillbeauty.entity.*;
import com.letschillbeauty.enums.BookingStatus;
import com.letschillbeauty.exception.BadRequestException;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.mapper.BookingMapper;
import com.letschillbeauty.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final StaffRepository staffRepository;
    private final SalonServiceRepository salonServiceRepository;
    private final BranchRepository branchRepository;
    private final BookingMapper bookingMapper;

    public BookingService(BookingRepository bookingRepository, StaffRepository staffRepository,
                          SalonServiceRepository salonServiceRepository, BranchRepository branchRepository,
                          BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.staffRepository = staffRepository;
        this.salonServiceRepository = salonServiceRepository;
        this.branchRepository = branchRepository;
        this.bookingMapper = bookingMapper;
    }

    @Transactional
    public BookingResponse createBooking(User customer, BookingRequest request) {
        SalonService service = salonServiceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Service", "id", request.getServiceId()));

        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", request.getBranchId()));

        Staff staff;
        if (request.getStaffId() != null) {
            staff = staffRepository.findById(request.getStaffId())
                    .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", request.getStaffId()));
            if (!staff.getBranch().getId().equals(branch.getId())) {
                throw new BadRequestException("Staff member does not belong to the selected branch");
            }
        } else {
            // Auto-assign first available active staff in the branch
            List<Staff> availableStaff = staffRepository.findByBranchIdAndIsActiveTrue(branch.getId());
            if (availableStaff.isEmpty()) {
                throw new BadRequestException("No staff available at the selected branch");
            }
            staff = availableStaff.get(0);
        }

        if (!service.getBranch().getId().equals(branch.getId())) {
            throw new BadRequestException("Service is not available at the selected branch");
        }

        LocalTime endTime = request.getStartTime().plusMinutes(service.getDurationMinutes());

        List<Booking> conflicts = bookingRepository.findConflictingBookings(
                staff.getId(), request.getBookingDate(), request.getStartTime(), endTime);

        if (!conflicts.isEmpty()) {
            throw new BadRequestException("The selected time slot is already booked");
        }

        Booking booking = Booking.builder()
                .customer(customer)
                .staff(staff)
                .salonService(service)
                .branch(branch)
                .bookingDate(request.getBookingDate())
                .startTime(request.getStartTime())
                .endTime(endTime)
                .status(BookingStatus.CONFIRMED)
                .notes(request.getNotes())
                .totalPrice(service.getPrice())
                .build();

        booking = bookingRepository.save(booking);
        return bookingMapper.toResponse(booking);
    }

    @Transactional(readOnly = true)
    public PagedResponse<BookingResponse> getMyBookings(User customer, int page, int size) {
        Page<Booking> bookingPage = bookingRepository.findByCustomerId(
                customer.getId(), PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "bookingDate")));

        List<BookingResponse> content = bookingPage.getContent().stream()
                .map(bookingMapper::toResponse)
                .collect(Collectors.toList());

        return new PagedResponse<>(content, bookingPage.getNumber(), bookingPage.getSize(),
                bookingPage.getTotalElements(), bookingPage.getTotalPages(), bookingPage.isLast());
    }

    @Transactional
    public BookingResponse cancelBooking(Long bookingId, User customer) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", bookingId));

        if (!booking.getCustomer().getId().equals(customer.getId())) {
            throw new BadRequestException("You can only cancel your own bookings");
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new BadRequestException("Only confirmed bookings can be cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED_BY_CUSTOMER);
        booking = bookingRepository.save(booking);
        return bookingMapper.toResponse(booking);
    }

    // Admin methods

    @Transactional(readOnly = true)
    public PagedResponse<BookingResponse> getAllBookings(int page, int size) {
        Page<Booking> bookingPage = bookingRepository.findAll(
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "bookingDate")));

        List<BookingResponse> content = bookingPage.getContent().stream()
                .map(bookingMapper::toResponse)
                .collect(Collectors.toList());

        return new PagedResponse<>(content, bookingPage.getNumber(), bookingPage.getSize(),
                bookingPage.getTotalElements(), bookingPage.getTotalPages(), bookingPage.isLast());
    }

    @Transactional
    public BookingResponse updateBookingStatus(Long bookingId, BookingStatus status) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", bookingId));

        booking.setStatus(status);
        booking = bookingRepository.save(booking);
        return bookingMapper.toResponse(booking);
    }

    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", bookingId));
        return bookingMapper.toResponse(booking);
    }

    // Customer bookings (admin view)

    public List<BookingResponse> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId).stream()
                .map(bookingMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Staff methods

    @Transactional(readOnly = true)
    public PagedResponse<BookingResponse> getStaffBookings(Long staffId, int page, int size) {
        Page<Booking> bookingPage = bookingRepository.findByStaffId(
                staffId, PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "bookingDate")));

        List<BookingResponse> content = bookingPage.getContent().stream()
                .map(bookingMapper::toResponse)
                .collect(Collectors.toList());

        return new PagedResponse<>(content, bookingPage.getNumber(), bookingPage.getSize(),
                bookingPage.getTotalElements(), bookingPage.getTotalPages(), bookingPage.isLast());
    }

    public List<Booking> getBookingsByStaffAndDate(Long staffId, LocalDate date) {
        return bookingRepository.findBookingsByStaffAndDate(staffId, date);
    }

    @Transactional
    public BookingResponse completeBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", "id", bookingId));
        booking.setStatus(BookingStatus.COMPLETED);
        booking = bookingRepository.save(booking);
        return bookingMapper.toResponse(booking);
    }
}
