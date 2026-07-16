package com.letschillbeauty.dto;

import java.time.LocalDateTime;

public class ReviewDto {

    private Long id;
    private Long bookingId;
    private Long customerId;
    private String customerName;
    private Long staffId;
    private String staffName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdDate;

    public ReviewDto() {
    }

    public ReviewDto(Long id, Long bookingId, Long customerId, String customerName,
                     Long staffId, String staffName, Integer rating, String comment,
                     LocalDateTime createdDate) {
        this.id = id;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.staffId = staffId;
        this.staffName = staffName;
        this.rating = rating;
        this.comment = comment;
        this.createdDate = createdDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long bookingId;
        private Long customerId;
        private String customerName;
        private Long staffId;
        private String staffName;
        private Integer rating;
        private String comment;
        private LocalDateTime createdDate;

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder bookingId(Long bookingId) { this.bookingId = bookingId; return this; }
        public Builder customerId(Long customerId) { this.customerId = customerId; return this; }
        public Builder customerName(String customerName) { this.customerName = customerName; return this; }
        public Builder staffId(Long staffId) { this.staffId = staffId; return this; }
        public Builder staffName(String staffName) { this.staffName = staffName; return this; }
        public Builder rating(Integer rating) { this.rating = rating; return this; }
        public Builder comment(String comment) { this.comment = comment; return this; }
        public Builder createdDate(LocalDateTime createdDate) { this.createdDate = createdDate; return this; }

        public ReviewDto build() {
            return new ReviewDto(id, bookingId, customerId, customerName, staffId,
                    staffName, rating, comment, createdDate);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Long getStaffId() { return staffId; }
    public void setStaffId(Long staffId) { this.staffId = staffId; }
    public String getStaffName() { return staffName; }
    public void setStaffName(String staffName) { this.staffName = staffName; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}
