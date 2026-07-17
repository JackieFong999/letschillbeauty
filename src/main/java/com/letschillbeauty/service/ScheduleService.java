package com.letschillbeauty.service;

import com.letschillbeauty.dto.ScheduleDto;
import com.letschillbeauty.entity.Branch;
import com.letschillbeauty.entity.ScheduleSetting;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.repository.BranchRepository;
import com.letschillbeauty.repository.ScheduleSettingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private final ScheduleSettingRepository scheduleSettingRepository;
    private final BranchRepository branchRepository;

    public ScheduleService(ScheduleSettingRepository scheduleSettingRepository,
                           BranchRepository branchRepository) {
        this.scheduleSettingRepository = scheduleSettingRepository;
        this.branchRepository = branchRepository;
    }

    @Transactional(readOnly = true)
    public List<ScheduleDto> getAllSchedule() {
        return scheduleSettingRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ScheduleDto> getScheduleByBranch(Long branchId) {
        return scheduleSettingRepository.findByBranchId(branchId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public ScheduleDto createOrUpdateSchedule(ScheduleDto dto) {
        Branch branch = branchRepository.findById(dto.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", dto.getBranchId()));

        Optional<ScheduleSetting> existing = scheduleSettingRepository
                .findByBranchIdAndDayOfWeek(branch.getId(), dto.getDayOfWeek());

        ScheduleSetting setting;
        if (existing.isPresent()) {
            setting = existing.get();
            setting.setOpenTime(dto.getOpenTime());
            setting.setCloseTime(dto.getCloseTime());
            setting.setLunchStart(dto.getLunchStart());
            setting.setLunchEnd(dto.getLunchEnd());
            setting.setIsHoliday(dto.getIsHoliday());
            setting.setHolidayName(dto.getHolidayName());
            setting.setIsSpecial(dto.getIsSpecial());
            setting.setSpecialName(dto.getSpecialName());
            setting.setSpecialStartTime(dto.getSpecialStartTime());
            setting.setSpecialEndTime(dto.getSpecialEndTime());
        } else {
            setting = ScheduleSetting.builder()
                    .branch(branch)
                    .dayOfWeek(dto.getDayOfWeek())
                    .openTime(dto.getOpenTime())
                    .closeTime(dto.getCloseTime())
                    .lunchStart(dto.getLunchStart())
                    .lunchEnd(dto.getLunchEnd())
                    .isHoliday(dto.getIsHoliday() != null ? dto.getIsHoliday() : false)
                    .holidayName(dto.getHolidayName())
                    .isSpecial(dto.getIsSpecial() != null ? dto.getIsSpecial() : false)
                    .specialName(dto.getSpecialName())
                    .specialStartTime(dto.getSpecialStartTime())
                    .specialEndTime(dto.getSpecialEndTime())
                    .build();
        }

        setting = scheduleSettingRepository.save(setting);
        return toDto(setting);
    }

    @Transactional
    public ScheduleDto updateSchedule(Long id, ScheduleDto dto) {
        ScheduleSetting setting = scheduleSettingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule", "id", id));

        if (dto.getDayOfWeek() != null) setting.setDayOfWeek(dto.getDayOfWeek());
        if (dto.getOpenTime() != null) setting.setOpenTime(dto.getOpenTime());
        if (dto.getCloseTime() != null) setting.setCloseTime(dto.getCloseTime());
        setting.setLunchStart(dto.getLunchStart());
        setting.setLunchEnd(dto.getLunchEnd());
        if (dto.getIsHoliday() != null) setting.setIsHoliday(dto.getIsHoliday());
        setting.setHolidayName(dto.getHolidayName());
        if (dto.getIsSpecial() != null) setting.setIsSpecial(dto.getIsSpecial());
        setting.setSpecialName(dto.getSpecialName());
        setting.setSpecialStartTime(dto.getSpecialStartTime());
        setting.setSpecialEndTime(dto.getSpecialEndTime());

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
        dto.setBranchId(setting.getBranch().getId());
        dto.setDayOfWeek(setting.getDayOfWeek());
        dto.setOpenTime(setting.getOpenTime());
        dto.setCloseTime(setting.getCloseTime());
        dto.setLunchStart(setting.getLunchStart());
        dto.setLunchEnd(setting.getLunchEnd());
        dto.setIsHoliday(setting.getIsHoliday());
        dto.setHolidayName(setting.getHolidayName());
        dto.setIsSpecial(setting.getIsSpecial());
        dto.setSpecialName(setting.getSpecialName());
        dto.setSpecialStartTime(setting.getSpecialStartTime());
        dto.setSpecialEndTime(setting.getSpecialEndTime());
        return dto;
    }
}
