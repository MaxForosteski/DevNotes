package com.devnotes.infrastructure.persistence.jpa.repository;

import com.devnotes.domain.model.User;
import com.devnotes.infrastructure.persistence.jpa.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringUserJpaRepository extends JpaRepository<UserJpaEntity, Long> {
    Optional<UserJpaEntity> findByIdAndIsActiveTrue(Long id);
}
