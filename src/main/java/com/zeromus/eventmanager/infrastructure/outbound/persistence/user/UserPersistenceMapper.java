package com.zeromus.eventmanager.infrastructure.outbound.persistence.user;

import com.zeromus.eventmanager.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    UserEntity toEntity(User user);

    User toDomain(UserEntity dto);

}