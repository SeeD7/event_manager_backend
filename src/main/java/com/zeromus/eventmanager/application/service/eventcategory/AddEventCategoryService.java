package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.SaveEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.usecase.eventcategory.AddEventCategoryUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Optional;


@Service
public class AddEventCategoryService implements AddEventCategoryUseCase {

    private final LoadUserPort loadUserPort;
    private final SaveEventCategoryPort saveEventCategoryPort;

    public AddEventCategoryService(final LoadUserPort loadUserPort, final SaveEventCategoryPort saveEventCategoryPort) {
        this.loadUserPort = loadUserPort;
        this.saveEventCategoryPort = saveEventCategoryPort;
    }

    @Override
    public EventCategory execute(EventCategory eventCategory) {
        Optional<User> user = loadUserPort.findByUsername(eventCategory.getCreator().getUsername());

        if (user.isEmpty()) {
            throw new EntityNotFoundException("User with username doesn't exists");
        }

        eventCategory.setCreator(user.get());
        eventCategory.setCreatedDate(OffsetDateTime.now(ZoneId.systemDefault()));
        return saveEventCategoryPort.save(eventCategory);
    }
}
