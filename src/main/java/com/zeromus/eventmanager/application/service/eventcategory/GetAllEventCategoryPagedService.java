package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.GetAllEventCategoryPagedUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class GetAllEventCategoryPagedService implements GetAllEventCategoryPagedUseCase {

    private final LoadEventCategoryPort loadEventCategoryPort;

    public GetAllEventCategoryPagedService(final LoadEventCategoryPort loadEventCategoryPort) {
        this.loadEventCategoryPort = loadEventCategoryPort;
    }
    
    @Override
    public Page<EventCategory> execute(Pageable pageable) {
        return loadEventCategoryPort.findAllPaged(pageable);
    }
}
