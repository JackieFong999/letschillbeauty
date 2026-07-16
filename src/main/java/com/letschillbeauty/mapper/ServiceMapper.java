package com.letschillbeauty.mapper;

import com.letschillbeauty.dto.ServiceDto;
import com.letschillbeauty.entity.SalonService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServiceMapper {

    @Mapping(target = "branchId", source = "service.branch.id")
    @Mapping(target = "branchName", source = "service.branch.name")
    ServiceDto toDto(SalonService service);

    @Mapping(target = "branch", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "id", ignore = true)
    SalonService toEntity(ServiceDto dto);
}
