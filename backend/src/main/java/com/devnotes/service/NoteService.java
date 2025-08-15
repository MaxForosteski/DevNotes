package com.devnotes.service;

import com.devnotes.domain.exception.ResourceNotFoundException;
import com.devnotes.infrastructure.persistence.jpa.entity.Note;
import com.devnotes.repository.NoteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private static final Logger logger = LoggerFactory.getLogger(NoteService.class);

    @Autowired
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Transactional
    public Note createNote(Note note) {
        logger.info("Creating new note.");
        return noteRepository.save(note);
    }

    @Transactional(readOnly = true)
    public List<Note> getAllNotes() {
        logger.info("Getting all notes from database.");
        return noteRepository.findAll();
    }

    public Note getNoteById(Long id) {
        logger.debug("Getting note by id: {}", id);
        return noteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found"));
    }

    public Note updateNote(Long id, Note noteDetail) {
        logger.info("Updating note with id: {}", id);
        Note existingNote = getNoteById(id);

        existingNote.setTitle(noteDetail.getTitle());
        existingNote.setContent(noteDetail.getContent());

        return noteRepository.save(existingNote);
    }

}
