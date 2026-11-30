package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.GetAllEventCategoryUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;


@Service
public class GetAllEventCategoryService implements GetAllEventCategoryUseCase {

    private final LoadEventCategoryPort loadEventCategoryPort;

    public GetAllEventCategoryService(final LoadEventCategoryPort loadEventCategoryPort) {
        this.loadEventCategoryPort = loadEventCategoryPort;
    }

    @Override
    public List<EventCategory> execute() {
        return loadEventCategoryPort.findAll().stream().toList();
    }
}
