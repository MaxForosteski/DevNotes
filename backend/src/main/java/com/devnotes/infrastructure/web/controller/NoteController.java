package com.devnotes.infrastructure.web.controller;

import com.devnotes.application.ports.in.NoteUseCase;
import com.devnotes.application.ports.in.UserUseCase;
import com.devnotes.domain.model.Note;
import com.devnotes.domain.model.User;
import com.devnotes.infrastructure.persistence.mapper.NoteWebMapper;
import com.devnotes.infrastructure.persistence.mapper.UserWebMapper;
import com.devnotes.infrastructure.web.dto.NoteRequestDTO;
import com.devnotes.infrastructure.web.dto.NoteResponseDTO;
import com.devnotes.infrastructure.web.dto.UserResponseDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/notes")
public class NoteController {
    private final NoteUseCase noteUseCase;
    private final NoteWebMapper noteWebMapper;
    private final UserUseCase userUseCase;
    private final UserWebMapper userWebMapper;

    @PostMapping
    public ResponseEntity<NoteResponseDTO> createNote(@Valid @RequestBody NoteRequestDTO noteRequestDTO){
        Note noteToCreate = noteWebMapper.toDomain(noteRequestDTO);
        Note createdNote = noteUseCase.createNote(noteToCreate);
        User author = userUseCase.findUserById(createdNote.getId());
        UserResponseDTO authorDTO = userWebMapper.toResponseDTO(author);

        return new ResponseEntity<>(noteWebMapper.toResponseDTO(createdNote, authorDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponseDTO> updateNote(@PathVariable Long id, @Valid @RequestBody NoteRequestDTO noteRequestDTO){
        Note noteToUpdate = noteWebMapper.toDomain(noteRequestDTO);
        Note updatedNote = noteUseCase.updateNote(id, noteToUpdate);
        User author = userUseCase.findUserById(updatedNote.getId());
        UserResponseDTO authorDTO = userWebMapper.toResponseDTO(author);

        return ResponseEntity.ok(noteWebMapper.toResponseDTO(updatedNote, authorDTO));
    }

    @GetMapping
    public /*ResponseEntity<Page<NoteResponseDTO>>*/ ResponseEntity<String> getAllNotes(Pageable pageable) {
        return ResponseEntity.ok("Hello World!");
        /*
        Page<Note> notes = noteUseCase.getAllNotes(pageable);

        List<Long> authorIds = notes.getContent().stream()
                .map(Note::getAuthor)
                .distinct()
                .toList();

        Map<Long, User> authorsMap  = userUseCase.findBatchUserByIds(authorIds).stream()
                .collect(Collectors.toMap(User::getId, user -> user));

        Page<NoteResponseDTO> pageOfDTOs = notes.map(note -> {
            User author = authorsMap.get(note.getAuthor());
            UserResponseDTO authorDTO = userWebMapper.toResponseDTO(author);
            return noteWebMapper.toResponseDTO(note, authorDTO);
        });

        return ResponseEntity.ok(pageOfDTOs);*/
    }
}
