package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.DeleteUserPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class DeleteUserServiceTest {

    @Mock
    private DeleteUserPort deleteUserPort;

    @InjectMocks
    private DeleteUserService deleteUserService;

    @Test
    void deleteUser_WhenIdIsOk_ShouldCallRepository() {
        // When
        deleteUserService.execute(1L);

        // Then
        verify(deleteUserPort, times(1)).deleteById(any());
    }

    @Test
    void deleteUser_WhenIdIsUnknown_ShouldCallRepository() {
        // When
        deleteUserService.execute(2L);

        // Then
        verify(deleteUserPort, times(1)).deleteById(any());
    }
}