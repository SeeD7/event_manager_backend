package com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.DeleteEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.eventcategory.SaveEventCategoryPort;
import com.zeromus.eventmanager.domain.model.EventCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Component
public class EventCategoryPersistenceAdapter implements LoadEventCategoryPort, SaveEventCategoryPort, DeleteEventCategoryPort {

    private final SpringDataEventCategoryRepository repository;
    private final EventCategoryPersistenceMapper mapper;

    public EventCategoryPersistenceAdapter(final SpringDataEventCategoryRepository repository, final EventCategoryPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<EventCategory> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }


    @Override
    public Optional<EventCategory> findByName(String eventCategoryname) {
        return repository.findByEventCategoryname(eventCategoryname).map(mapper::toDomain);
    }

    @Override
    public List<EventCategory> findAll() {
        return StreamSupport.stream(repository.findAll().spliterator(), false).map(mapper::toDomain).toList();
    }

    @Override
    public Page<EventCategory> findAllPaged(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public EventCategory save(EventCategory currentEventCategory) {
        return mapper.toDomain(repository.save(mapper.toEntity(currentEventCategory)));
    }
}
