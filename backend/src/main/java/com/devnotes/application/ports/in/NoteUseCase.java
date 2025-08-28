package com.devnotes.application.ports.in;

import com.devnotes.domain.model.Note;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface NoteUseCase {
    public Note createNote(Note note);
    public Note updateNote(Long id, Note noteDetail);
    public void deleteNote(Long id);
    public Note getNoteById(Long id);
    public Page<Note> getAllNotes(Pageable pageable);
}
