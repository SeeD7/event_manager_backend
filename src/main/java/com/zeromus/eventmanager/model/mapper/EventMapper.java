package com.zeromus.eventmanager.model.mapper;

import com.zeromus.eventmanager.infrastructure.inbound.mapper.EventCategoryRestMapper;
import org.mapstruct.*;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserEntity;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCardDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventFormDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.UserDto;
import com.zeromus.eventmanager.model.entity.Event;
import com.zeromus.eventmanager.model.entity.EventWaitingList;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring", uses = {EventCategoryRestMapper.class})
public interface EventMapper {
    @Mapping(target = "creator", source = "creator")
    @Mapping(target = "lastUpdater", source = "lastUpdater")
    @Mapping(target = "isCurrentUserRegistered", ignore = true)
    @Mapping(target = "isCurrentUserInWaitingList", ignore = true)
    EventDto toDto(Event event, @Context UserEntity currentUser);

    @AfterMapping
    default void setRegistrationFlags(Event entity, @MappingTarget EventDto dto, @Context UserEntity currentUser) {
        if (currentUser != null && currentUser.getId() != null) {
            Long userId = currentUser.getId();

            boolean isRegistered = entity.getParticipants() != null && entity.getParticipants().stream()
                    .anyMatch(u -> u.getId().equals(userId));

            boolean isInWaitingList = entity.getWaitingList() != null && entity.getWaitingList().stream()
                    .anyMatch(u -> u.getUser().getId().equals(userId));

            dto.setIsCurrentUserRegistered(isRegistered);
            dto.setIsCurrentUserInWaitingList(isInWaitingList);
        } else {
            dto.setIsCurrentUserRegistered(false);
            dto.setIsCurrentUserInWaitingList(false);
        }
    }

    EventCardDto toCardDto (Event event);

    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "lastUpdater", ignore = true)
    Event toEntity(EventDto dto);

    Event toEntity(EventFormDto dto);

    default String mapUserToString(UserEntity user) {
        if (user == null) {
            return null;
        }
        return user.getUsername();
    }

    default UserEntity map(String value) {
            return null;
    }

    default List<UserDto> mapWaitingList(List<EventWaitingList> ewl, OldUserMapper userMapper) {
        if (ewl == null) {
            return new ArrayList<>();
        }
        return ewl.stream().map(EventWaitingList::getUser).map(userMapper::toDto).toList();
    }

    default Long mapListOfUserToLong(List<UserEntity> list) {
        if (list == null) {
            return null;
        }
        return (long) list.size();
    }

    default Long mapEventWaitingListToLong(List<EventWaitingList> list) {
        if (list == null) {
            return null;
        }
        return (long) list.size();
    }
}
