package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.utils.EventCategoryUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GetAllEventCategoryServiceTest {

    @Mock
    private LoadEventCategoryPort loadEventCategoryPort;

    @InjectMocks
    private GetAllEventCategoryService getAllEventCategoryService;

    @Test
    void getAllEventCategory_ShouldCallRepository() {
        // Given
        EventCategory start = EventCategoryUtils.generateEventCategory();
        when(loadEventCategoryPort.findAll()).thenReturn(Collections.singletonList(start));

        // When
        getAllEventCategoryService.execute();

        // Then
        verify(loadEventCategoryPort, times(1)).findAll();
    }
}
