package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.GetEventCategoryByNameUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.service.impl.EventCategoryService;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class GetEventCategoryByNameService implements GetEventCategoryByNameUseCase {

    private final LoadEventCategoryPort loadEventCategoryPort;

    public GetEventCategoryByNameService(final LoadEventCategoryPort loadEventCategoryPort) {
        this.loadEventCategoryPort = loadEventCategoryPort;
    }

    @Override
    public Optional<EventCategory> execute(String name) {
        return loadEventCategoryPort.findByName(name);
    }
}
