package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.PasswordEncoderPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.application.usecase.user.UpdatePasswordUseCase;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UpdatePasswordService implements UpdatePasswordUseCase {

	private final LoadUserPort loadUserPort;
	private final SaveUserPort saveUserPort;
	private final PasswordEncoderPort passwordEncoderPort;

	public UpdatePasswordService(final LoadUserPort loadUserPort, final SaveUserPort saveUserPort, final PasswordEncoderPort passwordEncoderPort) {
		this.loadUserPort = loadUserPort;
		this.saveUserPort = saveUserPort;
		this.passwordEncoderPort = passwordEncoderPort;
	}

	@Override
	@Transactional
	public void execute(Long id, String newPassword) {
		Optional<User> user = loadUserPort.findById(id);
		if (user.isEmpty()) {
			throw new EntityNotFoundException("User not found with ID: " + id);
		}
		user.get().setPassword(passwordEncoderPort.encode(newPassword));
		saveUserPort.save(user.get());
	}
}
