package com.letschillbeauty.mapper;

import com.letschillbeauty.dto.UserDto;
import com.letschillbeauty.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole().name())")
    @Mapping(target = "status", expression = "java(user.getStatus().name())")
    UserDto toDto(User user);
}
