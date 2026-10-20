package com.zeromus.eventmanager.utils;

import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.outbound.persistence.user.UserEntity;
import com.zeromus.eventmanager.model.enums.UserRole;

public class UserUtils {
    private UserUtils() {}

    public static User generateUser() {
        return new User(1L, "Havard", "Nadda", "Lulu", UserRole.ADMIN, "lulu.trutru@mail.com", "blerg");
    }

    public static UserEntity generateUserEntity() {
        return new UserEntity(1L, "Havard", "Nadda", "Lulu", UserRole.ADMIN, "lulu.trutru@mail.com", "blerg");
    }
}
