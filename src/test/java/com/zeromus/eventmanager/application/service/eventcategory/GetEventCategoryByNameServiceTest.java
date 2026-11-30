package com.zeromus.eventmanager.application.service.eventcategory;


import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.infrastructure.inbound.dto.EventCategoryDto;
import com.zeromus.eventmanager.utils.EventCategoryUtils;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetEventCategoryByNameServiceTest {

    @Mock
    private LoadEventCategoryPort loadEventCategoryPort;

    @InjectMocks
    private GetEventCategoryByNameService getEventCategoryByNameService;

    @Test
    void getEventCategoryByName_WhenNameIsUnknown_ShouldReturnException() {
        // Given
        when(loadEventCategoryPort.findByName("Sports")).thenReturn(Optional.empty());

        // When
        Optional<EventCategory> result = getEventCategoryByNameService.execute("Sports");

        // Then
        Assertions.assertThat(result).isNotPresent();
    }

    @Test
    void getEventCategoryByName_WhenNameIsOk_ShouldReturnEventCategory() {
        // Given
        EventCategory start = EventCategoryUtils.generateEventCategory();
        when(loadEventCategoryPort.findByName("Sports")).thenReturn(Optional.of(start));

        // When
        Optional<EventCategory> result = getEventCategoryByNameService.execute("Sports");

        // Then
        Assertions.assertThat(result).isEqualTo(Optional.of(start));
    }

}
