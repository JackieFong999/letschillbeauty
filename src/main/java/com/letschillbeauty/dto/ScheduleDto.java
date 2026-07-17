package com.letschillbeauty.dto;

import java.time.LocalTime;

public class ScheduleDto {

    private Long id;
    private Long branchId;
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

    public ScheduleDto() {
    }

    public ScheduleDto(Long id, Long branchId, Integer dayOfWeek,
                       LocalTime openTime, LocalTime closeTime,
                       LocalTime lunchStart, LocalTime lunchEnd,
                       Boolean isHoliday, String holidayName,
                       Boolean isSpecial, String specialName,
                       LocalTime specialStartTime, LocalTime specialEndTime) {
        this.id = id;
        this.branchId = branchId;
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Long branchId;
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

        Builder() {}

        public Builder id(Long id) { this.id = id; return this; }
        public Builder branchId(Long branchId) { this.branchId = branchId; return this; }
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

        public ScheduleDto build() {
            return new ScheduleDto(id, branchId, dayOfWeek,
                    openTime, closeTime, lunchStart, lunchEnd,
                    isHoliday, holidayName, isSpecial, specialName,
                    specialStartTime, specialEndTime);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBranchId() { return branchId; }
    public void setBranchId(Long branchId) { this.branchId = branchId; }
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
}
