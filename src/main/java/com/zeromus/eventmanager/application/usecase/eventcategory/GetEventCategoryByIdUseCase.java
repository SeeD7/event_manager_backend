package com.zeromus.eventmanager.application.usecase.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;

public interface GetEventCategoryByIdUseCase {
    EventCategory execute(Long id);
}
