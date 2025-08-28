package com.devnotes.application.ports.in;

import com.devnotes.domain.model.User;

import java.util.List;

public interface UserUseCase {
    public User findUserById(Long id);
    public List<User> findBatchUserByIds(List<Long> ids);
}
