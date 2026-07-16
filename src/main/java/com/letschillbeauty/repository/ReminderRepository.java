package com.letschillbeauty.repository;

import com.letschillbeauty.entity.Reminder;
import com.letschillbeauty.enums.ReminderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long> {

    List<Reminder> findByCustomerId(Long customerId);

    List<Reminder> findByStatusAndRemindAtBefore(ReminderStatus status, LocalDateTime before);

    List<Reminder> findByBookingId(Long bookingId);
}
