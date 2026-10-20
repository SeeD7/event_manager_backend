package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.usecase.user.GetUserByUsernameUseCase;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetUserByUsernameService implements GetUserByUsernameUseCase {

	private final LoadUserPort loadUserPort;

	public GetUserByUsernameService(final LoadUserPort loadUserPort) {
		this.loadUserPort = loadUserPort;
	}

	@Override
	public User execute(String username) {
		return loadUserPort.findByUsername(username)
				.orElseThrow(() -> new EntityNotFoundException("User not found with username: " + username));
	}
}
