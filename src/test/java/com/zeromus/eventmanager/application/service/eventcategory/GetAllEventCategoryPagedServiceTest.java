package com.zeromus.eventmanager.application.service.eventcategory;


import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.domain.model.EventCategory;
import com.zeromus.eventmanager.utils.EventCategoryUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GetAllEventCategoryPagedServiceTest {

    @Mock
    private LoadEventCategoryPort loadEventCategoryPort;

    @InjectMocks
    private GetAllEventCategoryPagedService getAllEventCategoryPagedService;

    @Test
    void getAllEventCategoryPages_ShouldCallRepository() {
        // Given
        EventCategory start = EventCategoryUtils.generateEventCategory();
        final Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.ASC, "id"));
        when(loadEventCategoryPort.findAllPaged(pageable)).thenReturn(new PageImpl<>(Collections.singletonList(start)));

        // When
        getAllEventCategoryPagedService.execute(pageable);

        // Then
        verify(loadEventCategoryPort, times(1)).findAllPaged((Pageable) any());
    }
}
