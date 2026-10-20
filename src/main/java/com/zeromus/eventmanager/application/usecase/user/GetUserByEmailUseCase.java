package com.zeromus.eventmanager.application.usecase.user;

import com.zeromus.eventmanager.domain.model.User;

public interface GetUserByEmailUseCase {
    User execute(String email);
}
