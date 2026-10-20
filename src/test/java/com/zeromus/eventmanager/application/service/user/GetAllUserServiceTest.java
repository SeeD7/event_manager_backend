package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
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

import static org.mockito.Mockito.*;
import static com.zeromus.eventmanager.utils.UserUtils.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class GetAllUserServiceTest {

    @Mock
    private LoadUserPort loadUserPort;

    @InjectMocks
    private GetAllUsersPagedService getAllUsersPagedService;

    @Test
    void getAllUsersPaged_ShouldCallRepository() {
        // Given
        final SearchUser search = new SearchUser();
        final Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.ASC, "id"));
        when(loadUserPort.findAll(search, pageable)).thenReturn(new PageImpl<>(Collections.singletonList(generateUser())));

        // When
        getAllUsersPagedService.execute(search, pageable);

        // Then
        verify(loadUserPort, times(1)).findAll(any(), any());
    }
}