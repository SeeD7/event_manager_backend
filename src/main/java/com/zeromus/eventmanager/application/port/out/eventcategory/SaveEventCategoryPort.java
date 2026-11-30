package com.zeromus.eventmanager.application.port.out.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;

public interface SaveEventCategoryPort {
    EventCategory save(EventCategory eventCategory);
}
