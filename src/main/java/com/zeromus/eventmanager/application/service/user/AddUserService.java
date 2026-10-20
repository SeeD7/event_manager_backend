package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.PasswordEncoderPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.application.usecase.user.AddUserUseCase;
import com.zeromus.eventmanager.domain.model.User;
import jakarta.persistence.EntityExistsException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddUserService implements AddUserUseCase {

    private final LoadUserPort loadUserPort;
    private final SaveUserPort saveUserPort;
    private final PasswordEncoderPort passwordEncoderPort;

    public AddUserService(final LoadUserPort loadUserPort, final SaveUserPort saveUserPort, final PasswordEncoderPort passwordEncoderPort) {
        this.loadUserPort = loadUserPort;
        this.saveUserPort = saveUserPort;
        this.passwordEncoderPort = passwordEncoderPort;
    }

    private static void ifPresentThrowException(Optional<User> user) {
        if (user.isPresent()) {
            throw new EntityExistsException("User with email or username already exists");
        }
    }

	@Override
    public User execute(User user) {
        user.setPassword(passwordEncoderPort.encode(user.getPassword()));
        ifPresentThrowException(loadUserPort.findByEmail(user.getEmail()));
        ifPresentThrowException(loadUserPort.findByUsername(user.getUsername()));
        return saveUserPort.save(user);
	}
}