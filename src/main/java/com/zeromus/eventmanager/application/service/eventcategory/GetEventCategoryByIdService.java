package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.GetEventCategoryByIdUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class GetEventCategoryByIdService implements GetEventCategoryByIdUseCase {

    public static final String EVENT_CATEGORY_NOT_FOUND_WITH_ID = "EventCategory not found with ID: ";

    private final LoadEventCategoryPort loadEventCategoryPort;

    public GetEventCategoryByIdService(final LoadEventCategoryPort loadEventCategoryPort) {
        this.loadEventCategoryPort = loadEventCategoryPort;
    }

    @Override
    public EventCategory execute(Long id) {
        Optional<EventCategory> eventCategory = loadEventCategoryPort.findById(id);
        return eventCategory.orElseThrow(() -> new EntityNotFoundException(EVENT_CATEGORY_NOT_FOUND_WITH_ID + id));
    }
}
