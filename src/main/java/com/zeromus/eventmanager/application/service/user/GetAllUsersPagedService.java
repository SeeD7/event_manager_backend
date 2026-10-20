package com.zeromus.eventmanager.application.service.user;

import com.zeromus.eventmanager.application.port.out.user.LoadUserPort;
import com.zeromus.eventmanager.application.usecase.user.GetAllUsersPagedUseCase;
import com.zeromus.eventmanager.domain.model.User;
import com.zeromus.eventmanager.infrastructure.outbound.search.SearchUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class GetAllUsersPagedService implements GetAllUsersPagedUseCase {

	private final LoadUserPort loadUserPort;

	public GetAllUsersPagedService(final LoadUserPort loadUserPort) {
		this.loadUserPort = loadUserPort;
	}

	@Override
    public Page<User> execute(SearchUser search, Pageable pageable) {
		return loadUserPort.findAll(search, pageable);
	}
}
