package com.devnotes.application.ports.out;

import com.devnotes.domain.model.User;

import java.util.Optional;

public interface UserRepositoryPort {
    public Optional<User> findById(Long id);
}
