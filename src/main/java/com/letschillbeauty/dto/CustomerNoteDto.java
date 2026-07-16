package com.letschillbeauty.dto;

import java.time.LocalDateTime;

public class CustomerNoteDto {

    private Long id;
    private Long customerId;
    private String customerName;
    private Long staffId;
    private String staffName;
    private String content;
    private LocalDateTime createdDate;

    public CustomerNoteDto() {
    }

    public CustomerNoteDto(Long id, Long customerId, String customerName,
                           Long staffId, String staffName, String content,
                           LocalDateTime createdDate) {
        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.staffId = staffId;
        this.staffName = staffName;
        this.content = content;
        this.createdDate = createdDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long customerId;
        private String customerName;
        private Long staffId;
        private String staffName;
        private String content;
        private LocalDateTime createdDate;

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder customerId(Long customerId) { this.customerId = customerId; return this; }
        public Builder customerName(String customerName) { this.customerName = customerName; return this; }
        public Builder staffId(Long staffId) { this.staffId = staffId; return this; }
        public Builder staffName(String staffName) { this.staffName = staffName; return this; }
        public Builder content(String content) { this.content = content; return this; }
        public Builder createdDate(LocalDateTime createdDate) { this.createdDate = createdDate; return this; }

        public CustomerNoteDto build() {
            return new CustomerNoteDto(id, customerId, customerName, staffId,
                    staffName, content, createdDate);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public Long getStaffId() { return staffId; }
    public void setStaffId(Long staffId) { this.staffId = staffId; }
    public String getStaffName() { return staffName; }
    public void setStaffName(String staffName) { this.staffName = staffName; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}
