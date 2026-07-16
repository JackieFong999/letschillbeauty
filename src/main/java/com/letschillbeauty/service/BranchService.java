package com.letschillbeauty.service;

import com.letschillbeauty.dto.BranchDto;
import com.letschillbeauty.entity.Branch;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.repository.BranchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BranchService {

    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public List<BranchDto> getAllBranches() {
        return branchRepository.findByIsActiveTrue().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public BranchDto getBranchById(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", id));
        return toDto(branch);
    }

    @Transactional
    public BranchDto createBranch(BranchDto dto) {
        Branch branch = Branch.builder()
                .name(dto.getName())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .description(dto.getDescription())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .build();

        branch = branchRepository.save(branch);
        return toDto(branch);
    }

    @Transactional
    public BranchDto updateBranch(Long id, BranchDto dto) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", id));

        if (dto.getName() != null) branch.setName(dto.getName());
        if (dto.getAddress() != null) branch.setAddress(dto.getAddress());
        if (dto.getPhone() != null) branch.setPhone(dto.getPhone());
        if (dto.getEmail() != null) branch.setEmail(dto.getEmail());
        if (dto.getDescription() != null) branch.setDescription(dto.getDescription());
        if (dto.getIsActive() != null) branch.setIsActive(dto.getIsActive());

        branch = branchRepository.save(branch);
        return toDto(branch);
    }

    @Transactional
    public void deleteBranch(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", id));
        branch.setIsActive(false);
        branchRepository.save(branch);
    }

    private BranchDto toDto(Branch branch) {
        BranchDto dto = new BranchDto();
        dto.setId(branch.getId());
        dto.setName(branch.getName());
        dto.setAddress(branch.getAddress());
        dto.setPhone(branch.getPhone());
        dto.setEmail(branch.getEmail());
        dto.setDescription(branch.getDescription());
        dto.setIsActive(branch.getIsActive());
        return dto;
    }
}
