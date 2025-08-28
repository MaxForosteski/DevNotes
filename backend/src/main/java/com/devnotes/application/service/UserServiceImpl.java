package com.devnotes.application.service;

import com.devnotes.application.ports.in.UserUseCase;
import com.devnotes.domain.exception.UserNotFoundException;
import com.devnotes.domain.model.User;
import com.devnotes.application.ports.out.UserRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserUseCase {

    private final UserRepositoryPort userRepository;
    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    public UserServiceImpl(UserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public User findUserById(Long id) {
        logger.info("Getting user by id:{}", id);
        Optional<User> userOptional = userRepository.findById(id);
        return userOptional.orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findBatchUserByIds(List<Long> ids) {
        return ids.stream()
                .map(this::findUserById)
                .collect(Collectors.toList());
    }

}
