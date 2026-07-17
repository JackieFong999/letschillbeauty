package com.letschillbeauty.service;

import com.letschillbeauty.dto.StaffDto;
import com.letschillbeauty.entity.Branch;
import com.letschillbeauty.entity.Staff;
import com.letschillbeauty.entity.User;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.repository.BranchRepository;
import com.letschillbeauty.repository.StaffRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

@Service
public class StaffService {

    private final StaffRepository staffRepository;
    private final BranchRepository branchRepository;

    public StaffService(StaffRepository staffRepository, BranchRepository branchRepository) {
        this.staffRepository = staffRepository;
        this.branchRepository = branchRepository;
    }

    @Transactional(readOnly = true)
    public List<StaffDto> getAllActiveStaff() {
        return staffRepository.findAll().stream()
                .filter(Staff::getIsActive)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<StaffDto> getStaffByBranch(Long branchId) {
        return staffRepository.findByBranchIdAndIsActiveTrue(branchId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public StaffDto getStaffById(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
        return toDto(staff);
    }

    @Transactional
    public StaffDto createStaff(StaffDto dto) {
        Branch branch = branchRepository.findById(dto.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", dto.getBranchId()));

        Staff staff = Staff.builder()
                .branch(branch)
                .name(dto.getName())
                .title(dto.getTitle())
                .bio(dto.getBio())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .build();

        staff = staffRepository.save(staff);
        return toDto(staff);
    }

    @Transactional
    public StaffDto updateStaff(Long id, StaffDto dto) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));

        if (dto.getName() != null) staff.setName(dto.getName());
        if (dto.getTitle() != null) staff.setTitle(dto.getTitle());
        if (dto.getBio() != null) staff.setBio(dto.getBio());
        if (dto.getIsActive() != null) staff.setIsActive(dto.getIsActive());

        staff = staffRepository.save(staff);
        return toDto(staff);
    }

    @Transactional
    public void deleteStaff(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
        staff.setIsActive(false);
        staffRepository.save(staff);
    }

    private StaffDto toDto(Staff staff) {
        StaffDto dto = new StaffDto();
        dto.setId(staff.getId());
        dto.setBranchId(staff.getBranch().getId());
        dto.setBranchName(staff.getBranch().getName());
        if (staff.getUser() != null) {
            dto.setUserId(staff.getUser().getId());
            dto.setUserName(staff.getUser().getFirstName() + " " + staff.getUser().getLastName());
        }
        dto.setName(staff.getName());
        dto.setTitle(staff.getTitle());
        dto.setBio(staff.getBio());
        dto.setIsActive(staff.getIsActive());
        dto.setServices(
            staff.getServices() != null
                ? staff.getServices().stream().map(s -> s.getId()).collect(Collectors.toList())
                : new ArrayList<>()
        );
        return dto;
    }
}
