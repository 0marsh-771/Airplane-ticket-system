package org.example.airplaneticketsystem.mapper;

import org.example.airplaneticketsystem.dto.UserRequestDto;
import org.example.airplaneticketsystem.dto.UserResponseDto;
import org.example.airplaneticketsystem.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "ticket", ignore = true)
    UserResponseDto toDto(UserEntity user);

    UserEntity toEntity(UserRequestDto dto);
}
