package com.letschillbeauty.service;

import com.letschillbeauty.dto.ScheduleDto;
import com.letschillbeauty.entity.ScheduleSetting;
import com.letschillbeauty.entity.Staff;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.repository.ScheduleSettingRepository;
import com.letschillbeauty.repository.StaffRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private final ScheduleSettingRepository scheduleSettingRepository;
    private final StaffRepository staffRepository;

    public ScheduleService(ScheduleSettingRepository scheduleSettingRepository,
                           StaffRepository staffRepository) {
        this.scheduleSettingRepository = scheduleSettingRepository;
        this.staffRepository = staffRepository;
    }

    @Transactional(readOnly = true)
    public List<ScheduleDto> getAllSchedule() {
        return scheduleSettingRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<ScheduleDto> getScheduleByStaff(Long staffId) {
        return scheduleSettingRepository.findByStaffId(staffId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public ScheduleDto createOrUpdateSchedule(ScheduleDto dto) {
        Staff staff = staffRepository.findById(dto.getStaffId())
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", dto.getStaffId()));

        ScheduleSetting setting = scheduleSettingRepository
                .findByStaffIdAndDayOfWeek(staff.getId(), dto.getDayOfWeek())
                .orElse(null);

        if (setting == null) {
            setting = ScheduleSetting.builder()
                    .staff(staff)
                    .dayOfWeek(dto.getDayOfWeek())
                    .startTime(dto.getStartTime())
                    .endTime(dto.getEndTime())
                    .isAvailable(dto.getIsAvailable() != null ? dto.getIsAvailable() : true)
                    .build();
        } else {
            setting.setStartTime(dto.getStartTime());
            setting.setEndTime(dto.getEndTime());
            setting.setIsAvailable(dto.getIsAvailable() != null ? dto.getIsAvailable() : true);
        }

        setting = scheduleSettingRepository.save(setting);
        return toDto(setting);
    }

    @Transactional
    public void deleteSchedule(Long id) {
        scheduleSettingRepository.deleteById(id);
    }

    private ScheduleDto toDto(ScheduleSetting setting) {
        ScheduleDto dto = new ScheduleDto();
        dto.setId(setting.getId());
        dto.setStaffId(setting.getStaff().getId());
        dto.setStaffName(setting.getStaff().getName());
        dto.setDayOfWeek(setting.getDayOfWeek());
        dto.setStartTime(setting.getStartTime());
        dto.setEndTime(setting.getEndTime());
        dto.setIsAvailable(setting.getIsAvailable());
        return dto;
    }
}
