package com.devnotes.infrastructure.persistence.mapper;

import com.devnotes.domain.model.User;
import com.devnotes.infrastructure.persistence.jpa.entity.UserJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class UserPersistenceMapper {
    public User toEntity(UserJpaEntity userJpaEntity) {
        User user = new User();

        user.setId(userJpaEntity.getId());
        user.setName(userJpaEntity.getName());
        user.setEmail(userJpaEntity.getEmail());
        user.setPassword(userJpaEntity.getPassword());

        return user;
    }

    public UserJpaEntity toJpaEntity(User user) {
        UserJpaEntity userJpaEntity = new UserJpaEntity();

        userJpaEntity.setId(user.getId());
        userJpaEntity.setName(user.getName());
        userJpaEntity.setEmail(user.getEmail());
        userJpaEntity.setPassword(user.getPassword());

        return userJpaEntity;
    }
}
