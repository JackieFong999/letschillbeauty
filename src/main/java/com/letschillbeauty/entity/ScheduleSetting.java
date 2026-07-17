package com.letschillbeauty.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "branch_schedule")
public class ScheduleSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @Column(name = "day_of_week", nullable = false)
    private Integer dayOfWeek;

    @Column(name = "open_time")
    private LocalTime openTime;

    @Column(name = "close_time")
    private LocalTime closeTime;

    @Column(name = "lunch_start")
    private LocalTime lunchStart;

    @Column(name = "lunch_end")
    private LocalTime lunchEnd;

    @Column(name = "is_holiday")
    private Boolean isHoliday;

    @Column(name = "holiday_name")
    private String holidayName;

    @Column(name = "is_special")
    private Boolean isSpecial;

    @Column(name = "special_name")
    private String specialName;

    @Column(name = "special_start_time")
    private LocalTime specialStartTime;

    @Column(name = "special_end_time")
    private LocalTime specialEndTime;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "last_modified_date")
    private LocalDateTime lastModifiedDate;

    @Version
    private Long version;

    public ScheduleSetting() {
    }

    public ScheduleSetting(Long id, Branch branch, Integer dayOfWeek,
                           LocalTime openTime, LocalTime closeTime,
                           LocalTime lunchStart, LocalTime lunchEnd,
                           Boolean isHoliday, String holidayName,
                           Boolean isSpecial, String specialName,
                           LocalTime specialStartTime, LocalTime specialEndTime,
                           LocalDateTime createdDate, LocalDateTime lastModifiedDate,
                           Long version) {
        this.id = id;
        this.branch = branch;
        this.dayOfWeek = dayOfWeek;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.lunchStart = lunchStart;
        this.lunchEnd = lunchEnd;
        this.isHoliday = isHoliday;
        this.holidayName = holidayName;
        this.isSpecial = isSpecial;
        this.specialName = specialName;
        this.specialStartTime = specialStartTime;
        this.specialEndTime = specialEndTime;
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
        private Integer dayOfWeek;
        private LocalTime openTime;
        private LocalTime closeTime;
        private LocalTime lunchStart;
        private LocalTime lunchEnd;
        private Boolean isHoliday;
        private String holidayName;
        private Boolean isSpecial;
        private String specialName;
        private LocalTime specialStartTime;
        private LocalTime specialEndTime;
        private LocalDateTime createdDate;
        private LocalDateTime lastModifiedDate;
        private Long version;

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder branch(Branch branch) { this.branch = branch; return this; }
        public Builder dayOfWeek(Integer dayOfWeek) { this.dayOfWeek = dayOfWeek; return this; }
        public Builder openTime(LocalTime openTime) { this.openTime = openTime; return this; }
        public Builder closeTime(LocalTime closeTime) { this.closeTime = closeTime; return this; }
        public Builder lunchStart(LocalTime lunchStart) { this.lunchStart = lunchStart; return this; }
        public Builder lunchEnd(LocalTime lunchEnd) { this.lunchEnd = lunchEnd; return this; }
        public Builder isHoliday(Boolean isHoliday) { this.isHoliday = isHoliday; return this; }
        public Builder holidayName(String holidayName) { this.holidayName = holidayName; return this; }
        public Builder isSpecial(Boolean isSpecial) { this.isSpecial = isSpecial; return this; }
        public Builder specialName(String specialName) { this.specialName = specialName; return this; }
        public Builder specialStartTime(LocalTime specialStartTime) { this.specialStartTime = specialStartTime; return this; }
        public Builder specialEndTime(LocalTime specialEndTime) { this.specialEndTime = specialEndTime; return this; }
        public Builder createdDate(LocalDateTime createdDate) { this.createdDate = createdDate; return this; }
        public Builder lastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; return this; }
        public Builder version(Long version) { this.version = version; return this; }

        public ScheduleSetting build() {
            return new ScheduleSetting(id, branch, dayOfWeek,
                    openTime, closeTime, lunchStart, lunchEnd,
                    isHoliday, holidayName, isSpecial, specialName,
                    specialStartTime, specialEndTime,
                    createdDate, lastModifiedDate, version);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Branch getBranch() { return branch; }
    public void setBranch(Branch branch) { this.branch = branch; }
    public Integer getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(Integer dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public LocalTime getOpenTime() { return openTime; }
    public void setOpenTime(LocalTime openTime) { this.openTime = openTime; }
    public LocalTime getCloseTime() { return closeTime; }
    public void setCloseTime(LocalTime closeTime) { this.closeTime = closeTime; }
    public LocalTime getLunchStart() { return lunchStart; }
    public void setLunchStart(LocalTime lunchStart) { this.lunchStart = lunchStart; }
    public LocalTime getLunchEnd() { return lunchEnd; }
    public void setLunchEnd(LocalTime lunchEnd) { this.lunchEnd = lunchEnd; }
    public Boolean getIsHoliday() { return isHoliday; }
    public void setIsHoliday(Boolean isHoliday) { this.isHoliday = isHoliday; }
    public String getHolidayName() { return holidayName; }
    public void setHolidayName(String holidayName) { this.holidayName = holidayName; }
    public Boolean getIsSpecial() { return isSpecial; }
    public void setIsSpecial(Boolean isSpecial) { this.isSpecial = isSpecial; }
    public String getSpecialName() { return specialName; }
    public void setSpecialName(String specialName) { this.specialName = specialName; }
    public LocalTime getSpecialStartTime() { return specialStartTime; }
    public void setSpecialStartTime(LocalTime specialStartTime) { this.specialStartTime = specialStartTime; }
    public LocalTime getSpecialEndTime() { return specialEndTime; }
    public void setSpecialEndTime(LocalTime specialEndTime) { this.specialEndTime = specialEndTime; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    public LocalDateTime getLastModifiedDate() { return lastModifiedDate; }
    public void setLastModifiedDate(LocalDateTime lastModifiedDate) { this.lastModifiedDate = lastModifiedDate; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
