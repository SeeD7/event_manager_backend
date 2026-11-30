package com.zeromus.eventmanager.service.impl;


import java.util.*;

import com.zeromus.eventmanager.application.service.eventcategory.GetEventCategoryByIdService;
import com.zeromus.eventmanager.application.usecase.user.GetUserByIdUseCase;
import com.zeromus.eventmanager.application.usecase.user.GetUserByUsernameUseCase;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.exceptions.EventNotPublishedException;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCardDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventFormDto;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory.EventCategoryPersistenceMapper;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserEntity;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserPersistenceMapper;
import com.zeromus.eventmanager.model.entity.Event;
import com.zeromus.eventmanager.model.entity.EventWaitingList;
import com.zeromus.eventmanager.model.enums.EventState;
import com.zeromus.eventmanager.model.mapper.EventMapper;
import com.zeromus.eventmanager.model.search.SearchEvent;
import com.zeromus.eventmanager.repository.EventRepository;
import com.zeromus.eventmanager.service.IEventService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

import static com.zeromus.eventmanager.model.enums.EventState.PUBLISHED;
import static java.util.Collections.singletonList;

@Service("eventService")
@Transactional
@AllArgsConstructor
public class EventService implements IEventService {

    private final EventRepository repository;
    private final EventMapper mapper;
    private final GetUserByIdUseCase getUserById;
    private final GetUserByUsernameUseCase getUserByUsername;
    private final GetEventCategoryByIdService  getEventCategoryById;
    private final UserPersistenceMapper userMapper;
    private final EventCategoryPersistenceMapper eventCategoryMapper;


    public EventDto getEventById(Long id) {
        Optional<Event> event = repository.findById(id);
        return event.map(e -> mapper.toDto(e, getCurrentAuthenticatedUser()))
                .orElseThrow(() -> new EntityNotFoundException("Event not found with ID: " + id));

    }

    public List<EventDto> getAllEventsSearched(SearchEvent search) {
        return repository.findAll(search).stream().map(e -> mapper.toDto(e, getCurrentAuthenticatedUser())).toList();
    }

    public Page<EventDto> getAllEventsPaged(SearchEvent search, Pageable pageable) {
        UserEntity user = getCurrentAuthenticatedUser();
        return repository.findAll(search, pageable).map(e -> mapper.toDto(e, user));
    }

    public List<EventCardDto> getAllEventsList(int type, OffsetDateTime date) {
        OffsetDateTime startDate = date.truncatedTo(ChronoUnit.DAYS);
        OffsetDateTime endDate;

        switch (type) {
            case 2 -> {
                startDate = startDate.withDayOfMonth(1);
                endDate = startDate.plusMonths(1);
            }
            case 3 -> {
                startDate = startDate.withDayOfMonth(1).withMonth(1);
                endDate = startDate.plusYears(1);
            }
            default ->  endDate = startDate.plusDays(1);
        }
        return repository.findByStateInAndStartDateBetweenOrderByStartDate(singletonList(PUBLISHED), startDate, endDate)
                .stream().map(mapper::toCardDto).toList();
    }

    public EventDto addEvent(EventFormDto newDto) {
        Event newEvent = mapper.toEntity(newDto);
        newEvent.setLastUpdater(getCurrentAuthenticatedUser());
        newEvent.setState(EventState.DRAFT);
        newEvent.setCreatedDate(OffsetDateTime.now(ZoneId.systemDefault()));
        return mapper.toDto(repository.save(newEvent), getCurrentAuthenticatedUser());
    }

    public EventDto updateEvent(EventFormDto updateDto) {
        Optional<Event> eventToUpdate = repository.findById(updateDto.getId());

        return eventToUpdate.map(event -> {
            event.setLastUpdater(getCurrentAuthenticatedUser());
            event.setLastUpdatedDate(OffsetDateTime.now(ZoneId.systemDefault()));
            event.setName(updateDto.getName());
            event.setDescription(updateDto.getDescription());
            event.setLocation(updateDto.getLocation());
            Set<EventCategory> categories = updateDto.getCategory().stream().map(c -> getEventCategoryById.execute(c.getId())).collect(Collectors.toSet());

            //@TODO : Remove the mapping
            event.setCategory(categories.stream().map(eventCategoryMapper::toEntity).collect(Collectors.toSet()));
            event.setState(updateDto.getState());
            event.setAllDay(updateDto.isAllDay());
            event.setStartDate(updateDto.getStartDate());
            event.setEndDate(updateDto.getEndDate());
            event.setSpotsAvailable(updateDto.getSpotsAvailable());
            return mapper.toDto(repository.save(event), getCurrentAuthenticatedUser());
        }).orElseThrow(() -> new EntityNotFoundException("Event not found with ID: " + updateDto.getId()));
    }

    @Transactional
    public EventDto addParticipant(Long idEvent, Long idUser) throws EventNotPublishedException {
        Optional<Event> optEvent = repository.findById(idEvent);
        if (optEvent.isPresent()) {
            Event event = optEvent.get();
            if(!event.getState().equals(PUBLISHED)){
                throw new EventNotPublishedException();
            }

            User user = getUserById.execute(idUser);

            //@TODO Remove the mapping for migration
            UserEntity userEntity = userMapper.toEntity(user);

            if(!Objects.isNull(event.getSpotsAvailable()) && event.getSpotsAvailable() > 0 && event.getParticipants().size() >= event.getSpotsAvailable()){
                event.addInWaintingList(userEntity);
            } else {
                event.addParticipant(userEntity);
            }

            return mapper.toDto(repository.save(event), userEntity);
        } else {
            throw new EntityNotFoundException("Event not found with ID: " + idEvent);
        }
    }

    public EventDto removeParticipant(Long idEvent, Long idUser) {
        Optional<Event> optEvent = repository.findById(idEvent);
        if (optEvent.isPresent()) {
            Event event = optEvent.get();
            User user = getUserById.execute(idUser);

            //@TODO Remove the mapping for migration
            UserEntity userEntity = userMapper.toEntity(user);

            if(event.getParticipants().contains(userEntity)) {
                event.removeParticipant(userEntity);
                if (event.getSpotsAvailable() > 0 && !event.getWaitingList().isEmpty()) {
                    UserEntity next = repository.findNextUserInWaitingList(event.getId());
                    event.removeFromWaitingList(next);
                    event.addParticipant(next);
                }
            } else if (event.getWaitingList().stream().map(EventWaitingList::getUser).toList().contains(userEntity)){
                event.removeFromWaitingList(userEntity);
            }
            return mapper.toDto(repository.save(event), userEntity);
        } else {
            throw new EntityNotFoundException("Event not found with ID: " + idEvent);
        }
    }

    private UserEntity getCurrentAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!(authentication instanceof AnonymousAuthenticationToken)) {
            assert authentication != null;

            //@TODO Remove the mapping for migration
            return userMapper.toEntity(getUserByUsername.execute(authentication.getName()));

            // return getUserByUsername.execute(authentication.getName());
        } else {
            throw new AuthenticationServiceException("User not authenticated");
        }
    }

    @Override
    public EventDto changeState(Long idEvent, EventState state) {
        Optional<Event> optEvent = repository.findById(idEvent);
        if (optEvent.isPresent()) {
            Event event = optEvent.get();
            event.setState(state);
            return mapper.toDto(repository.save(event), getCurrentAuthenticatedUser());
        } else {
            throw new EntityNotFoundException("Event not found with ID: " + idEvent);
        }
    }
}
