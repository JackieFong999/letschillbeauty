package com.letschillbeauty.mapper;

import com.letschillbeauty.dto.ServiceDto;
import com.letschillbeauty.entity.Branch;
import com.letschillbeauty.entity.SalonService;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-17T00:55:23+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class ServiceMapperImpl implements ServiceMapper {

    @Override
    public ServiceDto toDto(SalonService service) {
        if ( service == null ) {
            return null;
        }

        ServiceDto.Builder serviceDto = ServiceDto.builder();

        serviceDto.branchId( serviceBranchId( service ) );
        serviceDto.branchName( serviceBranchName( service ) );
        serviceDto.id( service.getId() );
        serviceDto.name( service.getName() );
        serviceDto.description( service.getDescription() );
        serviceDto.durationMinutes( service.getDurationMinutes() );
        serviceDto.price( service.getPrice() );
        serviceDto.category( service.getCategory() );
        serviceDto.isActive( service.getIsActive() );

        return serviceDto.build();
    }

    @Override
    public SalonService toEntity(ServiceDto dto) {
        if ( dto == null ) {
            return null;
        }

        SalonService.Builder salonService = SalonService.builder();

        salonService.name( dto.getName() );
        salonService.description( dto.getDescription() );
        salonService.durationMinutes( dto.getDurationMinutes() );
        salonService.price( dto.getPrice() );
        salonService.category( dto.getCategory() );
        salonService.isActive( dto.getIsActive() );

        return salonService.build();
    }

    private Long serviceBranchId(SalonService salonService) {
        if ( salonService == null ) {
            return null;
        }
        Branch branch = salonService.getBranch();
        if ( branch == null ) {
            return null;
        }
        Long id = branch.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String serviceBranchName(SalonService salonService) {
        if ( salonService == null ) {
            return null;
        }
        Branch branch = salonService.getBranch();
        if ( branch == null ) {
            return null;
        }
        String name = branch.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
