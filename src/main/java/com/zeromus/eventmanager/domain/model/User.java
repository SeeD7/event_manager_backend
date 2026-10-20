package com.zeromus.eventmanager.domain.model;

import com.zeromus.eventmanager.model.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class User {
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private UserRole role;
    private String email;
    private String password;
}
