package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.utils.AssertionUtils;
import com.zeromus.eventmanager.utils.EventCategoryUtils;
import jakarta.persistence.EntityNotFoundException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetEventCategoryByIdServiceTest {

    @Mock
    private LoadEventCategoryPort loadEventCategoryPort;

    @InjectMocks
    private GetEventCategoryByIdService getEventCategoryByIdService;

    @Test
    void getEventCategoryById_WhenIdIsOk_ShouldReturnEventCategory() {
        // Given
        EventCategory start = EventCategoryUtils.generateEventCategory();
        when(loadEventCategoryPort.findById(1L)).thenReturn(Optional.of(start));

        // When
        EventCategory result = getEventCategoryByIdService.execute(1L);

        // Then
        Assertions.assertThat(result).isEqualTo(start);
    }



    @Test
    void getEventCategoryById_WhenIdIsUnknown_ShouldReturnException() {
        // Given
        when(loadEventCategoryPort.findById(2L)).thenReturn(Optional.empty());

        // When
        Exception ex = assertThrows(EntityNotFoundException.class, () -> getEventCategoryByIdService.execute(2L));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "EventCategory not found with ID: 2");
    }

}