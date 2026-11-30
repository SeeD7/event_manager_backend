package com.zeromus.eventmanager.application.usecase.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GetAllEventCategoryPagedUseCase {
    Page<EventCategory> execute(Pageable pageable);
}
