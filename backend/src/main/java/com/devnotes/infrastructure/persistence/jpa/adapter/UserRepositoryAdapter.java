package com.devnotes.infrastructure.persistence.jpa.adapter;

import com.devnotes.application.ports.out.UserRepositoryPort;
import com.devnotes.domain.model.User;
import com.devnotes.infrastructure.persistence.jpa.repository.SpringUserJpaRepository;
import com.devnotes.infrastructure.persistence.mapper.UserPersistenceMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final SpringUserJpaRepository springUserJpaRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    @Override
    public Optional<User> findById(Long id) {
        return springUserJpaRepository.findByIdAndIsActiveTrue(id)
                .map(userPersistenceMapper::toEntity);
    }
}
