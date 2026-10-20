package com.zeromus.eventmanager.application.usecase.user;

import com.zeromus.eventmanager.domain.model.User;

public interface UpdateUserUseCase {
    User execute(Long id, User user);
}
