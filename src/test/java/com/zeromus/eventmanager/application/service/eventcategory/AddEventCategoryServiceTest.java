package com.zeromus.eventmanager.application.service.eventcategory;

import com.zeromus.eventmanager.application.port.out.eventcategory.LoadEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.eventcategory.SaveEventCategoryPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.service.user.GetUserByUsernameService;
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

import static com.zeromus.eventmanager.utils.UserUtils.generateUser;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AddEventCategoryServiceTest {

    @Mock
    private SaveEventCategoryPort saveEventCategoryPort;

    @Mock
    private LoadUserPort loadUserPort;

    @InjectMocks
    private AddEventCategoryService addEventCategoryService;

    @Test
    void addEventCategory_ShouldReturnEventCategoryAndCallRepository() {
        // Given
        EventCategory start = EventCategoryUtils.generateEventCategory();
        when(saveEventCategoryPort.save(start)).thenReturn(start);
        when(loadUserPort.findByUsername("Lulu")).thenReturn(Optional.of(generateUser()));

        // When
        EventCategory result = addEventCategoryService.execute(start);

        // Then
        Assertions.assertThat(result).isEqualTo(start);
        verify(saveEventCategoryPort, times(1)).save(any());
    }
}
