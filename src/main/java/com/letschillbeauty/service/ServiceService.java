package com.letschillbeauty.service;

import com.letschillbeauty.dto.ServiceDto;
import com.letschillbeauty.entity.Branch;
import com.letschillbeauty.entity.SalonService;
import com.letschillbeauty.exception.ResourceNotFoundException;
import com.letschillbeauty.mapper.ServiceMapper;
import com.letschillbeauty.repository.BranchRepository;
import com.letschillbeauty.repository.SalonServiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceService {

    private final SalonServiceRepository salonServiceRepository;
    private final BranchRepository branchRepository;
    private final ServiceMapper serviceMapper;

    public ServiceService(SalonServiceRepository salonServiceRepository,
                          BranchRepository branchRepository, ServiceMapper serviceMapper) {
        this.salonServiceRepository = salonServiceRepository;
        this.branchRepository = branchRepository;
        this.serviceMapper = serviceMapper;
    }

    @Transactional(readOnly = true)
    public List<ServiceDto> getAllActiveServices() {
        return salonServiceRepository.findAll().stream()
                .filter(SalonService::getIsActive)
                .map(serviceMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<ServiceDto> getServicesByBranch(Long branchId) {
        return salonServiceRepository.findByBranchIdAndIsActiveTrue(branchId).stream()
                .map(serviceMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<ServiceDto> getServicesByBranchAndCategory(Long branchId, String category) {
        return salonServiceRepository.findByBranchIdAndIsActiveTrueAndCategory(branchId, category).stream()
                .map(serviceMapper::toDto)
                .collect(Collectors.toList());
    }

    public ServiceDto getServiceById(Long id) {
        SalonService service = salonServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));
        return serviceMapper.toDto(service);
    }

    @Transactional
    public ServiceDto createService(ServiceDto dto) {
        Branch branch = branchRepository.findById(dto.getBranchId())
                .orElseThrow(() -> new ResourceNotFoundException("Branch", "id", dto.getBranchId()));

        SalonService service = SalonService.builder()
                .branch(branch)
                .name(dto.getName())
                .description(dto.getDescription())
                .durationMinutes(dto.getDurationMinutes())
                .price(dto.getPrice())
                .category(dto.getCategory())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .build();

        service = salonServiceRepository.save(service);
        return serviceMapper.toDto(service);
    }

    @Transactional
    public ServiceDto updateService(Long id, ServiceDto dto) {
        SalonService service = salonServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));

        if (dto.getName() != null) service.setName(dto.getName());
        if (dto.getDescription() != null) service.setDescription(dto.getDescription());
        if (dto.getDurationMinutes() != null) service.setDurationMinutes(dto.getDurationMinutes());
        if (dto.getPrice() != null) service.setPrice(dto.getPrice());
        if (dto.getCategory() != null) service.setCategory(dto.getCategory());
        if (dto.getIsActive() != null) service.setIsActive(dto.getIsActive());

        service = salonServiceRepository.save(service);
        return serviceMapper.toDto(service);
    }

    @Transactional
    public void deleteService(Long id) {
        SalonService service = salonServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service", "id", id));
        service.setIsActive(false);
        salonServiceRepository.save(service);
    }
}
