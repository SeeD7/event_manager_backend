package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.PasswordEncoderPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.utils.AssertionUtils;
import jakarta.persistence.EntityExistsException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static com.zeromus.eventmanager.utils.UserUtils.generateUser;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class AddUserServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @Mock
    private SaveUserPort saveUserPort;

    @Mock
    private PasswordEncoderPort passwordEncoderPort;

    @InjectMocks
    private AddUserService addUserService;

    @Test
    void addUser_WhenIdIsOk_ShouldReturnUpdatedDtoAndCallRepository() {
        // Given
        when(loadUserPort.findByEmail("lulu.trutru@mail.com")).thenReturn(Optional.empty());
        when(loadUserPort.findByUsername("Lulu")).thenReturn(Optional.empty());
        when(saveUserPort.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        User updated = addUserService.execute(generateUser());

        // Then
        assertEquals("Havard", updated.getFirstName());
        verify(saveUserPort, times(1)).save(any(User.class));
    }

    @Test
    void addUser_WhenEmailAlreadyExists_ShouldReturnException() {
        // Given
        User user = generateUser();
        when(loadUserPort.findByEmail("lulu.trutru@mail.com")).thenReturn(Optional.of(user));

        //When
        Exception ex = assertThrows(EntityExistsException.class, () -> addUserService.execute(user));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User with email or username already exists");
    }

    @Test
    void addUser_WhenUsernameAlreadyExists_ShouldReturnException() {
        // Given
        User user = generateUser();
        when(loadUserPort.findByUsername("Lulu")).thenReturn(Optional.of(user));

        //When
        Exception ex = assertThrows(EntityExistsException.class, () -> addUserService.execute(user));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User with email or username already exists");
    }
}