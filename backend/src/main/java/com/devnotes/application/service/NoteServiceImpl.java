package com.devnotes.application.service;

import com.devnotes.application.ports.in.NoteUseCase;
import com.devnotes.application.ports.out.NoteRepositoryPort;
import com.devnotes.domain.exception.NoteNotFoundException;
import com.devnotes.domain.model.Note;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class NoteServiceImpl implements NoteUseCase {

    private final NoteRepositoryPort noteRepositoryPort;

    private final Logger logger = LoggerFactory.getLogger(NoteServiceImpl.class);

    public NoteServiceImpl(NoteRepositoryPort noteRepositoryPort){
        this.noteRepositoryPort = noteRepositoryPort;
    }

    @Override
    @Transactional
    public Note createNote(Note note) {
        logger.info("Creating new note.");
        return noteRepositoryPort.save(note);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Note> getAllNotes(Pageable pageable) {
        logger.info("Getting all notes from database.");
        return noteRepositoryPort.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Note getNoteById(Long id) {
        logger.debug("Getting note by id: {}", id);
        Optional<Note> noteOptional = noteRepositoryPort.findById(id);
        return noteOptional.orElseThrow(() -> new NoteNotFoundException("Note not found."));
    }

    @Override
    @Transactional
    public Note updateNote(Long id, Note noteDetail) {
        logger.info("Updating note with id: {}", id);
        Note existingNote = getNoteById(id);

        existingNote.setTitle(noteDetail.getTitle());
        existingNote.setContent(noteDetail.getContent());

        return noteRepositoryPort.save(existingNote);
    }

    @Override
    @Transactional
    public void deleteNote(Long id) {
        logger.info("Deleting note with id: {}", id);
        Note noteToInactive = getNoteById(id);

        noteToInactive.desactivate();

        noteRepositoryPort.save(noteToInactive);
    }
}
