package com.zeromus.eventmanager.application.port.out.user;

import com.zeromus.eventmanager.domain.model.User;

public interface SaveUserPort {
    User save(User currentUser);
}
