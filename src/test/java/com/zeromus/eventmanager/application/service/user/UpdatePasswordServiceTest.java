package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.PasswordEncoderPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.domain.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static com.zeromus.eventmanager.utils.UserUtils.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class UpdatePasswordServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @Mock
    private SaveUserPort saveUserPort;

    @Mock
    private PasswordEncoderPort passwordEncoderPort;

    @InjectMocks
    private UpdatePasswordService updatePasswordService;

    @Test
    void updatePassword_ShouldCallRepository() {
        // Given
        when(loadUserPort.findById(1L)).thenReturn(Optional.of(generateUser()));

        // When
        updatePasswordService.execute(1L, "Blerg");

        // Then
        verify(saveUserPort, times(1)).save(any(User.class));

    }
}