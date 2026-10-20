package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.usecase.user.GetUserByEmailUseCase;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetUserByEmailService implements GetUserByEmailUseCase {

	private final LoadUserPort loadUserPort;

	public GetUserByEmailService(final LoadUserPort loadUserPort) {
		this.loadUserPort = loadUserPort;
	}

	@Override
	public User execute(String email) {
		return loadUserPort.findByEmail(email)
				.orElseThrow(() -> new EntityNotFoundException("User not found with email: " + email));
	}
}
