package com.zeromus.eventmanager.utils;

import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory.EventCategoryEntity;

public class EventCategoryUtils {
    private EventCategoryUtils() {}

    public static EventCategory generateEventCategory() {
        return EventCategory.builder().id(1L).name("Sport").creator(UserUtils.generateUser()).lastUpdater(UserUtils.generateUser()).build();
    }

    public static EventCategoryEntity generateEventCategoryEntity() {
        return EventCategoryEntity.builder().id(1L).name("Sport").build();
    }
}
