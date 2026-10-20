package com.zeromus.eventmanager.model.mapper;

import com.zeromus.eventmanager.infrastructure.inbound.dto.SecuredUserDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.UserDto;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OldUserMapper {
    // Mapping pour sortie : NE PAS exposer le password
    UserDto toDto(UserEntity user);

    // Si besoin explicite d'un DTO avec mot de passe (rare pour sortie),
    @Mapping(target = "password", source = "password")
    SecuredUserDto toSecuredDto(UserEntity user);

    // Mapping inverse pour entité depuis DTO de sortie -> password ignoré
    @InheritInverseConfiguration(name = "toDto")
    @Mapping(target = "password", ignore = true)
    UserEntity toEntity(UserDto dto);

    // Mapping pour création/entrée (Secure DTO contient password)
    @InheritInverseConfiguration(name = "toSecuredDto")
    UserEntity toEntity(SecuredUserDto dto);

    Iterable<UserEntity> toIterableEntity(Iterable<UserDto> dtos);

    Iterable<UserDto> toIterableDto(Iterable<UserEntity> entitys);
}
