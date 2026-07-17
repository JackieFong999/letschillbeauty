package com.letschillbeauty.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String name;

    @Column
    private String title;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(name = "is_active")
    private Boolean isActive;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "staff_service",
        joinColumns = @JoinColumn(name = "staff_id"),
        inverseJoinColumns = @JoinColumn(name = "service_id")
    )
    private List<SalonService> services = new ArrayList<>();

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "last_modified_date")
    private LocalDateTime lastModifiedDate;

    @Version
    private Long version;

    public Staff() {
    }

    public Staff(Long id, Branch branch, User user, String name, String title,
                 String bio, Boolean isActive, LocalDateTime createdDate,
                 LocalDateTime lastModifiedDate, Long version) {
        this.id = id;
        this.branch = branch;
        this.user = user;
        this.name = name;
        this.title = title;
        this.bio = bio;
        this.isActive = isActive;
        this.createdDate = createdDate;
        this.lastModifiedDate = lastModifiedDate;
        this.version = version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Branch branch;
        private User user;
        private String name;
        private String title;
        private String bio;
        private Boolean isActive;
        private LocalDateTime createdDate;
        private LocalDateTime lastModifiedDate;
        private Long version;

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder branch(Branch branch) { this.branch = branch; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder bio(String bio) { this.bio = bio; return this; }
        public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public Builder createdDate(LocalDateTime createdDate) { this.createdDate = createdDate; return this; }
        public Builder lastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public Staff build() {
            return new Staff(id, branch, user, name, title, bio, isActive,
                    createdDate, lastModifiedDate, version);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Branch getBranch() { return branch; }
    public void setBranch(Branch branch) { this.branch = branch; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public List<SalonService> getServices() { return services; }
    public void setServices(List<SalonService> services) { this.services = services; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    public LocalDateTime getLastModifiedDate() { return lastModifiedDate; }
    public void setLastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
