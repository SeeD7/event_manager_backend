package com.zeromus.eventmanager.application.usecase.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;

public interface AddEventCategoryUseCase {
    EventCategory execute(EventCategory eventCategory);
}
