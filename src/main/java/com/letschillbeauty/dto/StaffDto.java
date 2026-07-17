package com.letschillbeauty.dto;

import java.util.ArrayList;
import java.util.List;

public class StaffDto {

    private Long id;
    private Long branchId;
    private String branchName;
    private Long userId;
    private String userName;
    private String name;
    private String title;
    private String bio;
    private Boolean isActive;
    private List<Long> services = new ArrayList<>();

    public StaffDto() {
    }

    public StaffDto(Long id, Long branchId, String branchName, Long userId,
                    String userName, String name, String title, String bio, Boolean isActive,
                    List<Long> services) {
        this.id = id;
        this.branchId = branchId;
        this.branchName = branchName;
        this.userId = userId;
        this.userName = userName;
        this.name = name;
        this.title = title;
        this.bio = bio;
        this.isActive = isActive;
        this.services = services;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long branchId;
        private String branchName;
        private Long userId;
        private String userName;
        private String name;
        private String title;
        private String bio;
        private Boolean isActive;
        private List<Long> services = new ArrayList<>();

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder branchId(Long branchId) { this.branchId = branchId; return this; }
        public Builder branchName(String branchName) { this.branchName = branchName; return this; }
        public Builder userId(Long userId) { this.userId = userId; return this; }
        public Builder userName(String userName) { this.userName = userName; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder bio(String bio) { this.bio = bio; return this; }
        public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public Builder services(List<Long> services) { this.services = services; return this; }

        public StaffDto build() {
            return new StaffDto(id, branchId, branchName, userId, userName,
                    name, title, bio, isActive, services);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    public List<Long> getServices() { return services; }
    public void setServices(List<Long> services) { this.services = services; }
}
