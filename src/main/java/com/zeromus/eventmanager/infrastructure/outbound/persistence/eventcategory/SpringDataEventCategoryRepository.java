package com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringDataEventCategoryRepository extends CrudRepository<EventCategoryEntity, Long>, PagingAndSortingRepository<EventCategoryEntity, Long>, JpaSpecificationExecutor<EventCategoryEntity> {

    Optional<EventCategoryEntity> findByEmail(String email);

    Optional<EventCategoryEntity> findByEventCategoryname(String eventCategoryname);
}
