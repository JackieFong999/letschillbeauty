package com.letschillbeauty.dto;

import java.math.BigDecimal;

public class ServiceDto {

    private Long id;
    private Long branchId;
    private String branchName;
    private String name;
    private String description;
    private Integer durationMinutes;
    private BigDecimal price;
    private String category;
    private Boolean isActive;

    public ServiceDto() {
    }

    public ServiceDto(Long id, Long branchId, String branchName, String name,
                      String description, Integer durationMinutes, BigDecimal price,
                      String category, Boolean isActive) {
        this.id = id;
        this.branchId = branchId;
        this.branchName = branchName;
        this.name = name;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.price = price;
        this.category = category;
        this.isActive = isActive;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long branchId;
        private String branchName;
        private String name;
        private String description;
        private Integer durationMinutes;
        private BigDecimal price;
        private String category;
        private Boolean isActive;

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder branchId(Long branchId) { this.branchId = branchId; return this; }
        public Builder branchName(String branchName) { this.branchName = branchName; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder durationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; return this; }
        public Builder price(BigDecimal price) { this.price = price; return this; }
        public Builder category(String category) { this.category = category; return this; }
        public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }

        public ServiceDto build() {
            return new ServiceDto(id, branchId, branchName, name, description,
                    durationMinutes, price, category, isActive);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
