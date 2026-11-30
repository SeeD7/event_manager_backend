package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.DeleteEventCategoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DeleteEventCategoryServiceTest {

    @Mock
    private DeleteEventCategoryPort deleteEventCategoryPort;

    @InjectMocks
    private DeleteEventCategoryService deleteEventCategoryService;

    @Test
    void deleteEventCategory_WhenIdIsOk_ShouldCallRepository() {
        // When
        deleteEventCategoryService.execute(1L);

        // Then
        verify(deleteEventCategoryPort, times(1)).deleteById(any());
    }
}
