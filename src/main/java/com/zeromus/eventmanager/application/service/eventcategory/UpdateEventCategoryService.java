package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.eventcategory.SaveEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.UpdateEventCategoryUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Optional;

@Service
public class UpdateEventCategoryService implements UpdateEventCategoryUseCase {

    public static final String EVENT_CATEGORY_NOT_FOUND_WITH_ID = "EventCategory not found with ID: ";

    private final LoadUserPort loadUserPort;
    private final SaveEventCategoryPort saveEventCategoryPort;
    private final LoadEventCategoryPort loadEventCategoryPort;

    public UpdateEventCategoryService(final LoadUserPort loadUserPort, final SaveEventCategoryPort saveEventCategoryPort, final LoadEventCategoryPort loadEventCategoryPort) {
        this.loadUserPort = loadUserPort;
        this.saveEventCategoryPort = saveEventCategoryPort;
        this.loadEventCategoryPort = loadEventCategoryPort;
    }

    @Override
    public EventCategory execute(Long id, EventCategory updated) {
        Optional<EventCategory> optEvent = loadEventCategoryPort.findById(id);
        return optEvent.map(event -> {
            Optional<User> user = loadUserPort.findByUsername(updated.getLastUpdater().getUsername());

            if (user.isEmpty()) {
                throw new EntityNotFoundException("User with username doesn't exists");
            }

            event.setLastUpdater(user.get());
            event.setLastUpdatedDate(OffsetDateTime.now(ZoneId.systemDefault()));
            event.setName(updated.getName());
            event.setIcon(updated.getIcon());
            return saveEventCategoryPort.save(event);
        }).orElseThrow(() -> new EntityNotFoundException(EVENT_CATEGORY_NOT_FOUND_WITH_ID + id));
    }
}
