package com.zeromus.eventmanager.infrastructure.inbound.mapper;

import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.inbound.dto.SecuredUserDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.UserDto;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserRestMapper {
    // Mapping pour sortie : NE PAS exposer le password
    UserDto toDto(User user);

    // Si besoin explicite d'un DTO avec mot de passe (rare pour sortie),
    @Mapping(target = "password", source = "password")
    SecuredUserDto toSecuredDto(User user);

    // Mapping inverse pour entité depuis DTO de sortie -> password ignoré
    @InheritInverseConfiguration(name = "toDto")
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDto dto);

    // Mapping pour création/entrée (Secure DTO contient password)
    @InheritInverseConfiguration(name = "toSecuredDto")
    User toEntity(SecuredUserDto dto);

    Iterable<User> toIterableEntity(Iterable<UserDto> dtos);

    Iterable<UserDto> toIterableDto(Iterable<User> entitys);
}
