package com.zeromus.eventmanager.application.service.user;


import com.zeromus.eventmanager.model.mapper.EventMapper;
import org.springframework.data.domain.*;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
import com.zeromus.eventmanager.model.enums.UserRole;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Arrays;
import java.util.logging.Logger;

import static java.util.Collections.singletonList;


@SpringBootTest
@ActiveProfiles("test")
class GetAllUserServiceTestIT {

    private static final Logger LOGGER = Logger.getLogger(GetAllUserServiceTestIT.class.getName());

    @Autowired
    private GetAllUsersPagedService getAllUsersPagedService;

    @MockitoBean
    private EventMapper eventMapper;

    @BeforeAll
    static void setup(@Autowired DataSource dataSource) {
        try (Connection conn = dataSource.getConnection()) {
            // Lance le script UNE SEULE FOIS pour toute la classe de test
            ScriptUtils.executeSqlScript(conn, new ClassPathResource("db/user/base.sql"));
        } catch (Exception e) {
            LOGGER.warning(Arrays.toString(e.getStackTrace()));
        }
    }

    @Test
    void getAllUsers_WhenSearchedByRole_ShouldReturnUsersPaged() {
        // Given
        SearchUser search = SearchUser.builder().role(singletonList(UserRole.ADMIN)).build();
        Pageable pageable = PageRequest.of(0, 1, Sort.by(Sort.Direction.ASC, "id"));

        // When
        Page<User> result = getAllUsersPagedService.execute(search, pageable);

        // Then
        Assertions.assertThat(result.getTotalElements()).isEqualTo(3);
        Assertions.assertThat(result.getNumberOfElements()).isEqualTo(1);
    }

    @Test
    void getAllUsers_WhenSearchedByMultipleRole_ShouldReturnUsersPaged() {
        // Given
        SearchUser search = SearchUser.builder().role(Arrays.asList(UserRole.ADMIN, UserRole.ORGANIZER)).build();
        Pageable pageable = PageRequest.of(2, 2, Sort.by(Sort.Direction.ASC, "id"));

        // When
        Page<User> result = getAllUsersPagedService.execute(search, pageable);

        // Then
        Assertions.assertThat(result.getTotalElements()).isEqualTo(5);
        Assertions.assertThat(result.getNumberOfElements()).isEqualTo(1);
    }


    @Test
    void getAllUsers_WhenSearchedByRoleAndFirstName_ShouldReturnUsersPaged() {
        // Given
        SearchUser search = SearchUser.builder().role(singletonList(UserRole.ADMIN)).firstName("Le").build();
        Pageable pageable = PageRequest.of(0, 2, Sort.by(Sort.Direction.ASC, "id"));

        // When
        Page<User> result = getAllUsersPagedService.execute(search, pageable);

        // Then
        Assertions.assertThat(result.getTotalElements()).isEqualTo(1);
        Assertions.assertThat(result.getNumberOfElements()).isEqualTo(1);
    }

    @Test
    void getAllUsers_WhenSearchedByNameAndFirstName_ShouldReturnUsersPaged() {
        // Given
        SearchUser search = SearchUser.builder().lastName("Nad").firstName("Le").build();
        Pageable pageable = PageRequest.of(0, 2, Sort.by(Sort.Direction.ASC, "id"));

        // When
        Page<User> result = getAllUsersPagedService.execute(search, pageable);

        // Then
        Assertions.assertThat(result.getTotalElements()).isEqualTo(2);
        Assertions.assertThat(result.getNumberOfElements()).isEqualTo(2);
    }
}