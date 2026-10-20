package com.zeromus.eventmanager.application.usecase.user;

import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GetAllUsersPagedUseCase {
    Page<User> execute(SearchUser search, Pageable pageable);
}
