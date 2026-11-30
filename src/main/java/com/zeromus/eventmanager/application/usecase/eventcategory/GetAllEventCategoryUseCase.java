package com.zeromus.eventmanager.application.usecase.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;

import java.util.List;

public interface GetAllEventCategoryUseCase {
    List<EventCategory> execute();
}
