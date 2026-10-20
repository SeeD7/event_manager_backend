package com.zeromus.eventmanager.service;

import com.zeromus.eventmanager.exceptions.EventNotPublishedException;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCardDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventFormDto;
import com.zeromus.eventmanager.model.enums.EventState;
import com.zeromus.eventmanager.model.search.SearchEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.OffsetDateTime;
import java.util.List;

public interface IEventService {

    EventDto getEventById(Long id);

    List<EventDto> getAllEventsSearched(SearchEvent search);

    Page<EventDto> getAllEventsPaged(SearchEvent search, Pageable pageable);

    EventDto addEvent(EventFormDto newDto);

    EventDto updateEvent(EventFormDto updateDto);

    EventDto addParticipant(Long idEvent, Long idUser) throws EventNotPublishedException;

    EventDto removeParticipant(Long idEvent, Long idUser);

    EventDto changeState(Long idEvent, EventState state);

    List<EventCardDto> getAllEventsList(int type, OffsetDateTime date);
}
