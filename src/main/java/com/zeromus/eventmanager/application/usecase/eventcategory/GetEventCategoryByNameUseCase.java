package com.zeromus.eventmanager.application.usecase.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;

import java.util.Optional;

public interface GetEventCategoryByNameUseCase {
    Optional<EventCategory> execute(String name);
}
