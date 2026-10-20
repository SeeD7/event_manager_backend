package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.application.usecase.user.UpdateUserUseCase;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UpdateUserService implements UpdateUserUseCase {

	private final LoadUserPort loadUserPort;
	private final SaveUserPort saveUserPort;

	public UpdateUserService(final LoadUserPort loadUserPort, final SaveUserPort saveUserPort) {
		this.loadUserPort = loadUserPort;
		this.saveUserPort = saveUserPort;
	}

	@Override
	@Transactional
	public User execute(Long id, User user) {
		Optional<User> e = loadUserPort.findById(id);
		if (e.isPresent()) {
			User currentUser = e.get();

			String firstName = user.getFirstName();
			if (!firstName.equals(currentUser.getFirstName())) {
				currentUser.setFirstName(firstName);
			}
			String lastName = user.getLastName();
			if (!lastName.equals(currentUser.getLastName())) {
				currentUser.setLastName(lastName);
			}
			String email = user.getEmail();
			if (!email.equals(currentUser.getEmail())) {
				Optional<User> testUserEmail = loadUserPort.findByEmail(user.getEmail());
				ifPresentThrowException(testUserEmail);
				currentUser.setEmail(email);
			}
			String username = user.getUsername();
			if (!username.equals(currentUser.getUsername())) {
				Optional<User> testUserUsername = loadUserPort.findByUsername(user.getUsername());
				ifPresentThrowException(testUserUsername);
				currentUser.setUsername(username);
			}
			return saveUserPort.save(currentUser);
		} else {
			throw new EntityNotFoundException("User not found with id: " + id);
		}
	}

	private static void ifPresentThrowException(Optional<User> user) {
		if (user.isPresent()) {
			throw new EntityExistsException("User with email or username already exists");
		}
	}
}
