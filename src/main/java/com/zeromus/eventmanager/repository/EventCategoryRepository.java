package com.zeromus.eventmanager.repository;

import com.zeromus.eventmanager.model.entity.OldEventCategory;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventCategoryRepository extends CrudRepository<OldEventCategory, Long>, PagingAndSortingRepository<OldEventCategory, Long>, JpaSpecificationExecutor<OldEventCategory> {

    Optional<OldEventCategory> findByName(String name);
}
