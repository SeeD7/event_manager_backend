package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.utils.AssertionUtils;
import jakarta.persistence.EntityNotFoundException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static com.zeromus.eventmanager.utils.UserUtils.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetUserByIdServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @InjectMocks
    private GetUserByIdService getUserByIdService;

    @Test
    void getUserById_WhenIdIsOk_ShouldReturnUser() {
        // Given
        User user = generateUser();
        when(loadUserPort.findById(1L)).thenReturn(Optional.of(user));

        // When
        User result = getUserByIdService.execute(1L);

        // Then
        Assertions.assertThat(result).isEqualTo(user);
    }

    @Test
    void getUserById_IsUnknown_ShouldReturnException() {
        // Given
        when(loadUserPort.findById(2L)).thenReturn(Optional.empty());

        // When
        Exception ex = assertThrows(EntityNotFoundException.class, () -> getUserByIdService.execute(2L));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User not found with ID: 2");
    }

}