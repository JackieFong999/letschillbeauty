package com.letschillbeauty.repository;

import com.letschillbeauty.entity.Booking;
import com.letschillbeauty.enums.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByCustomerId(Long customerId);

    Page<Booking> findByCustomerId(Long customerId, Pageable pageable);

    List<Booking> findByStaffId(Long staffId);

    Page<Booking> findByStaffId(Long staffId, Pageable pageable);

    List<Booking> findByBranchId(Long branchId);

    Page<Booking> findByBranchId(Long branchId, Pageable pageable);

    List<Booking> findByStatus(BookingStatus status);

    @Query("SELECT b FROM Booking b WHERE b.staff.id = :staffId AND b.bookingDate = :date " +
           "AND b.status IN ('CONFIRMED', 'COMPLETED')")
    List<Booking> findBookingsByStaffAndDate(@Param("staffId") Long staffId,
                                              @Param("date") LocalDate date);

    @Query("SELECT b FROM Booking b WHERE b.staff.id = :staffId AND b.bookingDate = :date " +
           "AND b.startTime < :endTime AND b.endTime > :startTime " +
           "AND b.status IN ('CONFIRMED', 'COMPLETED')")
    List<Booking> findConflictingBookings(@Param("staffId") Long staffId,
                                          @Param("date") LocalDate date,
                                          @Param("startTime") LocalTime startTime,
                                          @Param("endTime") LocalTime endTime);

    long countByBranchIdAndBookingDateAndStatus(Long branchId, LocalDate date, BookingStatus status);
}
