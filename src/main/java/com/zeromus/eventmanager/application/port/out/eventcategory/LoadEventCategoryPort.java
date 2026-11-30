package com.zeromus.eventmanager.application.port.out.eventcategory;

import com.zeromus.eventmanager.domain.model.EventCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface LoadEventCategoryPort {

    Optional<EventCategory> findById(Long id);

    Optional<EventCategory> findByName(String name);

    List<EventCategory> findAll();

    Page<EventCategory> findAllPaged(Pageable pageable);

}
