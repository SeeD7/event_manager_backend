package com.zeromus.eventmanager.infrastructure.inbound.mapper;


import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryLightDto;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EventCategoryRestMapper {

    @Mapping(target = "creator", source = "creator")
    @Mapping(target = "lastUpdater", source = "lastUpdater")
    EventCategoryDto toDto(EventCategory eventCategory);

    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "lastUpdater", ignore = true)
    EventCategory toEntity(EventCategoryDto dto);

    EventCategoryLightDto toLightDto(EventCategory eventCategory);

    default String mapUserToString(User user) {
        if (user == null) {
            return null;
        }
        return user.getUsername();
    }
}
