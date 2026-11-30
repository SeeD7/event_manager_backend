package com.zeromus.eventmanager.model.mapper;

import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryLightDto;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserEntity;
import com.zeromus.eventmanager.model.entity.OldEventCategory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OldEventCategoryMapper {

    @Mapping(target = "creator", source = "creator")
    @Mapping(target = "lastUpdater", source = "lastUpdater")
    EventCategoryDto toDto(OldEventCategory eventCategory);

    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "lastUpdater", ignore = true)
    OldEventCategory toEntity(EventCategoryDto dto);

    EventCategoryLightDto toLightDto(OldEventCategory eventCategory);

    default String mapUserToString(UserEntity user) {
        if (user == null) {
            return null;
        }
        return user.getUsername();
    }
}
