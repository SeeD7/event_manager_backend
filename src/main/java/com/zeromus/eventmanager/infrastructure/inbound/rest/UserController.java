package com.zeromus.eventmanager.infrastructure.inbound.rest;

import org.springframework.web.bind.annotation.*;
import com.zeromus.eventmanager.application.usecase.user.*;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
import lombok.RequiredArgsConstructor;
import com.zeromus.eventmanager.infrastructure.inbound.dto.SecuredUserDto;
import com.zeromus.eventmanager.infrastructure.inbound.dto.UserDto;
import com.zeromus.eventmanager.infrastructure.inbound.mapper.UserRestMapper;
import com.zeromus.eventmanager.model.enums.UserRole;

import jakarta.annotation.security.RolesAllowed;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import static org.springframework.http.HttpStatus.*;
import static org.apache.commons.lang3.StringUtils.isBlank;

@RestController
//@CrossOrigin
@RequiredArgsConstructor
public class UserController {

    public final GetUserByIdUseCase getUserByIdUseCase;
    public final GetUserByUsernameUseCase getUserByUsernameUseCase;
    public final GetUserByEmailUseCase getUserByEmailUseCase;
    public final GetAllUsersPagedUseCase getAllUsersPagedUseCase;
    public final AddUserUseCase addUserUseCase;
    public final UpdateUserUseCase updateUserUseCase;
    public final UpdateRoleUserUseCase updateRoleUserUseCase;
    public final UpdatePasswordUseCase updatePasswordUseCase;
    public final DeleteUserUseCase deleteUserUseCase;
    private final UserRestMapper mapper;

    /**
     * Create - Add a new user
     *
     * @param user An object user
     * @return The user object saved
     */
    @PostMapping("/user")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody SecuredUserDto user) {
        try {
            return new ResponseEntity<>(mapper.toDto(addUserUseCase.execute(mapper.toEntity(user))), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Read - Get one user
     *
     * @param id The id of the user
     * @return An User object full filled
     */
    @RolesAllowed({"USER", "ORGANIZER", "ADMIN"})
    @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable final Long id) {
        try {
            return new ResponseEntity<>(mapper.toDto(getUserByIdUseCase.execute(id)), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Read - Get one user by his email
     *
     * @param email The email of the user
     * @return An User object full filled
     */
    @RolesAllowed({"USER", "ORGANIZER", "ADMIN"})
    @GetMapping("/user/email/{email}")
    public ResponseEntity<UserDto> getUserByMail(@PathVariable final String email) {
        try {
            return new ResponseEntity<>(mapper.toDto(getUserByEmailUseCase.execute(email)), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Read - Get one user by his username
     *
     * @param username The username of the user
     * @return An User object full filled
     */
    @RolesAllowed({"USER", "ORGANIZER", "ADMIN"})
    @GetMapping("/user/username/{username}")
    public ResponseEntity<UserDto> getUserByUsername(@PathVariable final String username) {
        try {
            return new ResponseEntity<>(mapper.toDto(getUserByUsernameUseCase.execute(username)), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Read - Verify if an user exists or not for a username or email
     *
     * @param username The username of the user
     * @param email    The username of the user
     * @return True if it exists, else false
     */
    @GetMapping("/user/exists")
    public ResponseEntity<Boolean> exists(@RequestParam(required = false) final String username, @RequestParam(required = false) final String email) {
        if ((isBlank(username) && isBlank(email)) || (!isBlank(username) && !isBlank(email))) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
        if (!isBlank(username)) {
            try {
                getUserByUsernameUseCase.execute(username);
                return new ResponseEntity<>(Boolean.TRUE, OK);
            } catch (EntityNotFoundException _) {
                return new ResponseEntity<>(Boolean.FALSE, OK);
            } catch (Exception _) {
                return new ResponseEntity<>(BAD_REQUEST);
            }
        }
        if (!isBlank(email)) {
            try {
                getUserByEmailUseCase.execute(email);
                return new ResponseEntity<>(Boolean.TRUE, OK);
            } catch (EntityNotFoundException _) {
                return new ResponseEntity<>(Boolean.FALSE, OK);
            } catch (Exception _) {
                return new ResponseEntity<>(BAD_REQUEST);
            }
        }
        return new ResponseEntity<>(BAD_REQUEST);
    }

    /**
     * Read - Get all users
     *
     * @return - An Iterable object of User full filled
     */
    @RolesAllowed({"ADMIN"})
    @GetMapping("/users")
    public ResponseEntity<Page<UserDto>> getUsers(SearchUser search, Pageable pageable) {
        try {
            return new ResponseEntity<>(getAllUsersPagedUseCase.execute(search, pageable).map(mapper::toDto), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Update - Update an existing user
     *
     * @param id   - The id of the user to update
     * @param user - The user object updated
     * @return the updated user
     */
    @RolesAllowed({"USER", "ORGANIZER", "ADMIN"})
    @PutMapping("/user/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable final Long id, @RequestBody UserDto user) {
        try {
            return new ResponseEntity<>(mapper.toDto(updateUserUseCase.execute(id, mapper.toEntity(user))), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Update - Update the role of an existing user
     *
     * @param id   - The id of the user to update
     * @param role - The role to give
     * @return the updated user
     */
    @RolesAllowed({"ADMIN"})
    @PutMapping("/user/role/{id}")
    public ResponseEntity<UserDto> updateRoleUser(@PathVariable final Long id, final UserRole role) {
        try {
            return new ResponseEntity<>(mapper.toDto(updateRoleUserUseCase.execute(id, role)), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Update - Update the password of an existing user
     *
     * @param id       - The id of the user to update
     * @param password - The password to insert
     * @return the updated user
     */
    @PutMapping("/user/password/{id}")
    public ResponseEntity<Void> updatePasswordUser(@PathVariable final Long id, final String password) {
        try {
            updatePasswordUseCase.execute(id, password);
            return new ResponseEntity<>(OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }

    /**
     * Delete - Delete an user
     *
     * @param id - The id of the user to delete
     */
    @RolesAllowed({"ADMIN"})
    @DeleteMapping("/user/{id}")
    public void deleteUser(@PathVariable final Long id) {
        deleteUserUseCase.execute(id);
    }

    @GetMapping("/current-user")
    public ResponseEntity<UserDto> currentUser(Authentication authentication) {
        try {
            return new ResponseEntity<>(mapper.toDto(getUserByUsernameUseCase.execute(authentication.getName())), OK);
        } catch (Exception _) {
            return new ResponseEntity<>(BAD_REQUEST);
        }
    }
}
