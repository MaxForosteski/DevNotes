package com.devnotes.infrastructure.persistence.jpa.adapter;

import com.devnotes.application.ports.out.NoteRepositoryPort;
import com.devnotes.domain.model.Note;
import com.devnotes.infrastructure.persistence.jpa.entity.NoteJpaEntity;
import com.devnotes.infrastructure.persistence.jpa.repository.SpringNoteJpaRepository;
import com.devnotes.infrastructure.persistence.mapper.NotePersistenceMapper;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class NoteRepositoryAdapter implements NoteRepositoryPort {

    private final SpringNoteJpaRepository springNoteJpaRepository;
    private final NotePersistenceMapper notePersistenceMapper;

    @Override
    public Note save(Note note) {

        NoteJpaEntity noteJpaEntity = notePersistenceMapper.toJpaEntity(note);
        NoteJpaEntity savedEntity = springNoteJpaRepository.save(noteJpaEntity);

        return notePersistenceMapper.toEntity(savedEntity);
    }

    @Override
    public Page<Note> findAll(Pageable pageable) {
        return springNoteJpaRepository.findAllByIsActiveTrue(pageable)
                .map(notePersistenceMapper::toEntity);
    }

    @Override
    public Optional<Note> findById(Long id){
        return springNoteJpaRepository.findByIdAndIsActiveTrue(id)
                .map(notePersistenceMapper::toEntity);
    }
}
