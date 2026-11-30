package com.zeromus.eventmanager.utils;

import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryLightDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventFormDto;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.eventcategory.EventCategoryEntity;
import com.zeromus.eventmanager.model.entity.Event;
import com.zeromus.eventmanager.model.enums.EventState;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static java.time.OffsetDateTime.parse;

public class EventUtils {
    public static final String NAME = "Séance de papouilles & Câlin avec ma chérie";
    public static final String DESC = "Session obligatoire de détente avec les minets, Baphomette, et un gros câlin pour recharger les batteries.";
    public static final EventCategoryEntity CATEGORY_PERSO_ENTITY = EventCategoryEntity.builder().id(1L).name("Perso").build();
    public static final EventCategory CATEGORY_PERSO = EventCategory.builder().id(1L).name("Perso").build();
    public static final EventCategoryDto CATEGORY_PERSO_DTO = EventCategoryDto.builder().id(1L).name("Perso").build();
    public static final EventCategoryLightDto CATEGORY_PERSO_LIGHT = EventCategoryLightDto.builder().id(1L).name("Perso").build();

    private EventUtils() {
    }

    public static Event createValidTestEvent() {
        return Event.builder().id(1L).name(NAME).description(DESC).category(new HashSet<>(Set.of(CATEGORY_PERSO_ENTITY)))
                .state(EventState.PUBLISHED).allDay(false).startDate(parse("2026-06-17T18:30:00+02:00"))
                .endDate(parse("2026-06-17T20:00:00+02:00")).spotsAvailable(1L).participants(new ArrayList<>())
                .waitingList(new ArrayList<>())
                .build();
    }

    public static EventDto createValidTestEventDto() {
        return EventDto.builder().id(1L).name(NAME).description(DESC).category(new HashSet<>(Set.of(CATEGORY_PERSO_DTO)))
                .state(EventState.PUBLISHED).allDay(false).startDate(parse("2026-06-17T18:30:00+02:00"))
                .endDate(parse("2026-06-17T20:00:00+02:00")).spotsAvailable(1L).participants(new ArrayList<>())
                .waitingList(new ArrayList<>())
                .build();
    }

    public static EventFormDto createValidTestEventFormDto() {
        return EventFormDto.builder().id(1L).name(NAME).description(DESC).category(new HashSet<>(Set.of(CATEGORY_PERSO_LIGHT)))
                .state(EventState.PUBLISHED).allDay(false).startDate(parse("2026-06-17T18:30:00+02:00"))
                .endDate(parse("2026-06-17T20:00:00+02:00")).spotsAvailable(1L)
                .build();
    }
}
