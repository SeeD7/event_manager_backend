package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.DeleteUserPort;
import com.zeromus.eventmanager.application.usecase.user.DeleteUserUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeleteUserService implements DeleteUserUseCase {

    private final DeleteUserPort deleteUserPort;

    public DeleteUserService(final DeleteUserPort deleteUserPort) {
        this.deleteUserPort = deleteUserPort;
    }

	@Override
    @Transactional
    public void execute(final Long id) {
        deleteUserPort.deleteById(id);
    }
}
