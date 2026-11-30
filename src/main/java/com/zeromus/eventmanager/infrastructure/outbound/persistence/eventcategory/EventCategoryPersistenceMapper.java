package com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventCategoryPersistenceMapper {

    EventCategoryEntity toEntity(EventCategory eventCategory);

    EventCategory toDomain(EventCategoryEntity dto);
}