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
class GetUserByMailServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @InjectMocks
    private GetUserByEmailService getUserByEmailService;

    @Test
    void getUserByEmail_WhenMailIsOk_ShouldReturnUser() {
        // Given
        User user = generateUser();
        when(loadUserPort.findByEmail("lulu.trutru@mail.com")).thenReturn(Optional.of(user));

        // When
        User result = getUserByEmailService.execute("lulu.trutru@mail.com");

        // Then
        Assertions.assertThat(result).isEqualTo(user);
    }

    @Test
    void getUserByEmail_WhenMailIsUnknown_ShouldReturnException() {
        // Given
        when(loadUserPort.findByEmail("whatever@mail.com")).thenReturn(Optional.empty());

        // When
        Exception ex = assertThrows(EntityNotFoundException.class, () -> getUserByEmailService.execute("whatever@mail.com"));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User not found with email: whatever@mail.com");
    }
}