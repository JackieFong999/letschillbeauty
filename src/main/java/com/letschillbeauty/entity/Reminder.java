package com.letschillbeauty.entity;

import com.letschillbeauty.enums.ReminderStatus;
import com.letschillbeauty.enums.ReminderType;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminders")
public class Reminder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private User customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ReminderType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ReminderStatus status;

    @Column(name = "remind_at", nullable = false)
    private LocalDateTime remindAt;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "last_modified_date")
    private LocalDateTime lastModifiedDate;

    @Version
    private Long version;

    public Reminder() {
    }

    public Reminder(Long id, Booking booking, User customer, ReminderType type,
                    ReminderStatus status, LocalDateTime remindAt, LocalDateTime sentAt,
                    LocalDateTime createdDate, LocalDateTime lastModifiedDate, Long version) {
        this.id = id;
        this.booking = booking;
        this.customer = customer;
        this.type = type;
        this.status = status;
        this.remindAt = remindAt;
        this.sentAt = sentAt;
        this.createdDate = createdDate;
        this.lastModifiedDate = lastModifiedDate;
        this.version = version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Booking booking;
        private User customer;
        private ReminderType type;
        private ReminderStatus status;
        private LocalDateTime remindAt;
        private LocalDateTime sentAt;
        private LocalDateTime createdDate;
        private LocalDateTime lastModifiedDate;
        private Long version;

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder booking(Booking booking) { this.booking = booking; return this; }
        public Builder customer(User customer) { this.customer = customer; return this; }
        public Builder type(ReminderType type) { this.type = type; return this; }
        public Builder status(ReminderStatus status) { this.status = status; return this; }
        public Builder remindAt(LocalDateTime remindAt) { this.remindAt = remindAt; return this; }
        public Builder sentAt(LocalDateTime sentAt) { this.sentAt = sentAt; return this; }
        public Builder createdDate(LocalDateTime createdDate) { this.createdDate = createdDate; return this; }
        public Builder lastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public Reminder build() {
            return new Reminder(id, booking, customer, type, status, remindAt, sentAt,
                    createdDate, lastModifiedDate, version);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }
    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
    public ReminderType getType() { return type; }
    public void setType(ReminderType type) { this.type = type; }
    public ReminderStatus getStatus() { return status; }
    public void setStatus(ReminderStatus status) { this.status = status; }
    public LocalDateTime getRemindAt() { return remindAt; }
    public void setRemindAt(LocalDateTime remindAt) { this.remindAt = remindAt; }
    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    public LocalDateTime getLastModifiedDate() { return lastModifiedDate; }
    public void setLastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
