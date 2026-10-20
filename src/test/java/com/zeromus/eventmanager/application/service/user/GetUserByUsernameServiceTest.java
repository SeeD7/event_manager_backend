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

import static org.mockito.Mockito.*;
import static com.zeromus.eventmanager.utils.UserUtils.generateUser;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class GetUserByUsernameServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @InjectMocks
    private GetUserByUsernameService getUserByUsernameService;

    @Test
    void getUserByUsername_WhenUsernameIsOk_ShouldReturnUser() {
        // Given
        when(loadUserPort.findByUsername("Lulu")).thenReturn(Optional.of(generateUser()));

        // When
        User result = getUserByUsernameService.execute("Lulu");

        // Then
        Assertions.assertThat(result.getUsername()).isEqualTo("Lulu");
    }

    @Test
    void getUserByUsername_IsUnknown_ShouldReturnException() {
        // Given
        when(loadUserPort.findByUsername("Blerg")).thenReturn(Optional.empty());

        // When
        Exception ex = assertThrows(EntityNotFoundException.class, () -> getUserByUsernameService.execute("Blerg"));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User not found with username: Blerg");
    }
}