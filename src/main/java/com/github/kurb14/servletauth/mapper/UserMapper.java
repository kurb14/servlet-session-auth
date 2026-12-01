package com.github.kurb14.servletauth.mapper;

import com.github.kurb14.servletauth.dto.CreateUserDto;
import com.github.kurb14.servletauth.dto.ReadUserDto;
import com.github.kurb14.servletauth.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    ReadUserDto toReadUserDto(UserEntity userEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    UserEntity toEntity(CreateUserDto createUserDto);
}
