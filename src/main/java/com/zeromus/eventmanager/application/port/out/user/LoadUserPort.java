package com.zeromus.eventmanager.application.port.out.user;

import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface LoadUserPort {

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    Page<User> findAll(SearchUser search, Pageable pageable);
}
