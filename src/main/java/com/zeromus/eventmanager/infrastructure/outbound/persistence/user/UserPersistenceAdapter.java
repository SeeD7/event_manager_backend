package com.zeromus.eventmanager.infrastructure.outbound.persistence.user;

import com.zeromus.eventmanager.application.port.out.user.DeleteUserPort;
import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.port.out.user.SaveUserPort;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserPersistenceAdapter implements LoadUserPort, SaveUserPort, DeleteUserPort {

    private final SpringDataUserRepository repository;
    private final UserPersistenceMapper mapper;

    public UserPersistenceAdapter(final SpringDataUserRepository repository, final UserPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<User> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return repository.findByUsername(username).map(mapper::toDomain);
    }

    @Override
    public Page<User> findAll(SearchUser search, Pageable pageable) {
        return repository.findAll(search, pageable).map(mapper::toDomain);
    }

    @Override
    public User save(User currentUser) {
        return mapper.toDomain(repository.save(mapper.toEntity(currentUser)));
    }
}
