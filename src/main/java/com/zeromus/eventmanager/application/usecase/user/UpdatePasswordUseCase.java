package com.zeromus.eventmanager.application.usecase.user;

public interface UpdatePasswordUseCase {
    void execute(Long id, String newPassword);
}
