package com.zeromus.eventmanager.application.usecase.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;

public interface UpdateEventCategoryUseCase {
    EventCategory execute(Long id, EventCategory updated);
}
