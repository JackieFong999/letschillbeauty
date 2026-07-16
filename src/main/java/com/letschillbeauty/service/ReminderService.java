package com.letschillbeauty.service;

import com.letschillbeauty.entity.Booking;
import com.letschillbeauty.entity.Reminder;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.enums.ReminderStatus;
import com.letschillbeauty.enums.ReminderType;
import com.letschillbeauty.repository.BookingRepository;
import com.letschillbeauty.repository.ReminderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderService {

    private final ReminderRepository reminderRepository;
    private final BookingRepository bookingRepository;

    public ReminderService(ReminderRepository reminderRepository, BookingRepository bookingRepository) {
        this.reminderRepository = reminderRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Reminder createReminder(Long bookingId, User customer, ReminderType type, LocalDateTime remindAt) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));

        Reminder reminder = Reminder.builder()
                .booking(booking)
                .customer(customer)
                .type(type)
                .status(ReminderStatus.PENDING)
                .remindAt(remindAt)
                .build();

        return reminderRepository.save(reminder);
    }

    public List<Reminder> getPendingReminders() {
        return reminderRepository.findByStatusAndRemindAtBefore(
                ReminderStatus.PENDING, LocalDateTime.now());
    }

    @Transactional
    public Reminder markAsSent(Long reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new RuntimeException("Reminder not found: " + reminderId));
        reminder.setStatus(ReminderStatus.SENT);
        reminder.setSentAt(LocalDateTime.now());
        return reminderRepository.save(reminder);
    }

    @Transactional
    public Reminder markAsFailed(Long reminderId) {
        Reminder reminder = reminderRepository.findById(reminderId)
                .orElseThrow(() -> new RuntimeException("Reminder not found: " + reminderId));
        reminder.setStatus(ReminderStatus.FAILED);
        return reminderRepository.save(reminder);
    }
}
