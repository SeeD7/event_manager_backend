package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.model.enums.UserRole;
import com.zeromus.eventmanager.utils.AssertionUtils;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static com.zeromus.eventmanager.utils.UserUtils.generateUser;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class UpdateRoleUserServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @Mock
    private SaveUserPort saveUserPort;

    @InjectMocks
    private UpdateUserService updateUserService;

    @Test
    void updateUser_WhenIdIsOk_ShouldReturnUpdatedDtoAndCallRepository() {
        // Given
        Long userId = 1L;
        User patch = new User(userId, "Johnny", "Lothbrok", "Rara", UserRole.ADMIN, "ragnar.lothbrok@mail.com", "pswd");
        when(loadUserPort.findById(userId)).thenReturn(Optional.of(generateUser()));
        when(loadUserPort.findByEmail("ragnar.lothbrok@mail.com")).thenReturn(Optional.empty());
        when(loadUserPort.findByUsername("Rara")).thenReturn(Optional.empty());
        when(saveUserPort.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        User updated = updateUserService.execute(userId, patch);

        // Then
        assertEquals("Johnny", updated.getFirstName());
        verify(saveUserPort, times(1)).save(any(User.class));
    }

    @Test
    void updateUser_WhenIdIsOkAndNothingChanged_ShouldReturnUpdatedDtoAndCallRepository() {
        // Given
        Long userId = 1L;
        when(loadUserPort.findById(userId)).thenReturn(Optional.of(generateUser()));
        when(saveUserPort.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        //When
        User updated = updateUserService.execute(userId, generateUser());

        // Then
        assertEquals("Havard", updated.getFirstName());
        verify(saveUserPort, times(1)).save(any(User.class));
    }

    @Test
    void updateUser_WhenIdIsUnknown_ShouldReturnException() {
        // Given
        Long userId = 1L;
        User patch = new User(userId, "Ragnar", "Lothbrok", "Rara", UserRole.ADMIN, "lulu.trutru@mail.com", "pswd");
        when(loadUserPort.findById(2L)).thenReturn(Optional.empty());

        //When
        Exception ex = assertThrows(EntityNotFoundException.class, () -> updateUserService.execute(2L, patch));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User not found with id: 2");
    }

    @Test
    void updateUser_WhenEmailAlreadyExists_ShouldReturnException() {
        // Given
        Long userId = 1L;
        User patch = new User(userId, "Ragnar", "Lothbrok", "Rara", UserRole.ADMIN, "lala.trutru@mail.com", "pswd");
        when(loadUserPort.findById(userId)).thenReturn(Optional.of(generateUser()));
        when(loadUserPort.findByEmail("lala.trutru@mail.com")).thenReturn(Optional.of(generateUser()));

        //When
        Exception ex = assertThrows(EntityExistsException.class, () -> updateUserService.execute(1L, patch));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User with email or username already exists");
    }

    @Test
    void updateUser_WhenUsernameAlreadyExists_ShouldReturnException() {
        // Given
        Long userId = 1L;
        User patch = new User(userId, "Ragnar", "Lothbrok", "Rara", UserRole.ADMIN, "lulu.trutru@mail.com", "pswd");
        when(loadUserPort.findById(userId)).thenReturn(Optional.of(generateUser()));
        when(loadUserPort.findByUsername("Rara")).thenReturn(Optional.of(generateUser()));

        //When
        Exception ex = assertThrows(EntityExistsException.class, () -> updateUserService.execute(1L, patch));

        // Then
        AssertionUtils.assertExceptionMessageContains(ex, "User with email or username already exists");
    }
}