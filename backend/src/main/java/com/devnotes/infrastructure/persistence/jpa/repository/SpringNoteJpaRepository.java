package com.devnotes.infrastructure.persistence.jpa.repository;

import com.devnotes.infrastructure.persistence.jpa.entity.NoteJpaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpringNoteJpaRepository extends JpaRepository<NoteJpaEntity, Long> {
    Optional<NoteJpaEntity> findByIdAndIsActiveTrue(Long id);
    Page<NoteJpaEntity> findAllByIsActiveTrue(Pageable pageable);
}
