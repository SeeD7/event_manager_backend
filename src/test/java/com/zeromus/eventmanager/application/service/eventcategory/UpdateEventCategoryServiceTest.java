package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.eventcategory.SaveEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.utils.EventCategoryUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static com.zeromus.eventmanager.utils.UserUtils.generateUser;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UpdateEventCategoryServiceTest {

    @Mock
    private SaveEventCategoryPort saveEventCategoryPort;

    @Mock
    private LoadEventCategoryPort loadEventCategoryPort;

    @Mock
    private LoadUserPort loadUserPort;

    @InjectMocks
    private UpdateEventCategoryService updateEventCategoryService;

    @Test
    void updateEventCategory_WhenIdIsOk_ShouldReturnUpdatedDtoAndCallRepository() {
        // Given
        EventCategory start = EventCategoryUtils.generateEventCategory();
        when(loadEventCategoryPort.findById(1L)).thenReturn(Optional.of(start));
        when(loadUserPort.findByUsername("Lulu")).thenReturn(Optional.of(generateUser()));
        when(saveEventCategoryPort.save(any())).thenReturn(start);

        // When
        updateEventCategoryService.execute(1L, start);

        // Then
        verify(saveEventCategoryPort, times(1)).save(any());
    }
}
