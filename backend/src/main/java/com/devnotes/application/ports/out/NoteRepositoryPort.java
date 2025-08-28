package com.devnotes.application.ports.out;

import com.devnotes.domain.model.Note;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface NoteRepositoryPort {
    public Note save(Note note);
    public Page<Note> findAll(Pageable pageable);
    public Optional<Note> findById(Long id);
}
