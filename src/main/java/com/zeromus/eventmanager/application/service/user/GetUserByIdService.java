package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.usecase.user.GetUserByIdUseCase;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class GetUserByIdService implements GetUserByIdUseCase {

	private final LoadUserPort loadUserPort;

	public GetUserByIdService(final LoadUserPort loadUserPort) {
		this.loadUserPort = loadUserPort;
	}

	@Override
	public User execute(Long id) {
		return loadUserPort.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + id));
	}
}
