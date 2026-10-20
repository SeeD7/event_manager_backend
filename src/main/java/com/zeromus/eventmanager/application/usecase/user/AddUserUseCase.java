package com.zeromus.eventmanager.application.usecase.user;

import com.zeromus.eventmanager.domain.model.User;

public interface AddUserUseCase {
    User execute(User user);
}
