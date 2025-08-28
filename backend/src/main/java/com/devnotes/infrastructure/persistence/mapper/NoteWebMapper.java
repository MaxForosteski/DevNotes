package com.devnotes.infrastructure.persistence.mapper;

import com.devnotes.domain.model.Note;
import com.devnotes.infrastructure.web.dto.NoteRequestDTO;
import com.devnotes.infrastructure.web.dto.NoteResponseDTO;
import com.devnotes.infrastructure.web.dto.UserRequestDTO;
import com.devnotes.infrastructure.web.dto.UserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class NoteWebMapper {
    public Note toDomain(NoteRequestDTO noteRequestDTO) {
        Note note = new Note();

        note.setTitle(noteRequestDTO.getTitle());
        note.setContent(noteRequestDTO.getContent());
        note.setAuthor(noteRequestDTO.getAuthorId());

        return note;
    }

    public NoteResponseDTO toResponseDTO(Note note, UserResponseDTO userResponseDTO) {
        NoteResponseDTO noteResponseDTO = new NoteResponseDTO();
        UserResponseDTO author = new UserResponseDTO();

        noteResponseDTO.setId(note.getId());
        noteResponseDTO.setTitle(note.getTitle());
        noteResponseDTO.setContent(note.getContent());
        if(note.getAuthor() != null) {
            noteResponseDTO.setAuthor(author);
        }

        return noteResponseDTO;
    }
}
