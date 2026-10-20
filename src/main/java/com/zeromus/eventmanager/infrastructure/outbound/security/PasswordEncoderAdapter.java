package com.zeromus.eventmanager.infrastructure.outbound.security;

import com.zeromus.eventmanager.application.port.out.PasswordEncoderPort;
import com.zeromus.eventmanager.configuration.PasswordConfig;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoderAdapter implements PasswordEncoderPort {

    private final PasswordConfig passwordConfig;

    public PasswordEncoderAdapter(PasswordConfig passwordConfig) {
        this.passwordConfig = passwordConfig;
    }

    @Override
    public String encode(String rawPassword) {
        return passwordConfig.passwordEncoder().encode(rawPassword);
    }
}