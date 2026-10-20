package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.application.usecase.user.UpdateRoleUserUseCase;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.model.enums.UserRole;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UpdateRoleUserService implements UpdateRoleUserUseCase {

	private final LoadUserPort loadUserPort;
	private final SaveUserPort saveUserPort;

	public UpdateRoleUserService(final LoadUserPort loadUserPort, final SaveUserPort saveUserPort) {
		this.loadUserPort = loadUserPort;
		this.saveUserPort = saveUserPort;
	}

	@Override
	@Transactional
	public User execute(Long id, UserRole role) {
		Optional<User> e = loadUserPort.findById(id);
		if (e.isPresent()) {
			User currentUser = e.get();
			currentUser.setRole(role);
			return saveUserPort.save(currentUser);
		} else {
			throw new EntityNotFoundException("User not found with id: " + id);
		}
	}
}
