package com.zeromus.eventmanager.application.usecase.user;

import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.model.enums.UserRole;

public interface UpdateRoleUserUseCase {
    User execute(Long id, UserRole role);
}
