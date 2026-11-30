package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.DeleteEventCategoryPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.DeleteEventCategoryUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class DeleteEventCategoryService implements DeleteEventCategoryUseCase {

    private final DeleteEventCategoryPort deleteEventCategoryPort;

    public DeleteEventCategoryService(final DeleteEventCategoryPort deleteEventCategoryPort) {
        this.deleteEventCategoryPort = deleteEventCategoryPort;
    }

    @Override
    @Transactional
    public void execute(Long id) {
        deleteEventCategoryPort.deleteById(id);
    }
}
