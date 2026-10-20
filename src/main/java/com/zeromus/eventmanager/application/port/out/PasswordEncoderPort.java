package com.zeromus.eventmanager.application.port.out;

public interface PasswordEncoderPort {
    String encode(String rawPassword);
}
