package com.devnotes.infrastructure.persistence.mapper;

import com.devnotes.domain.model.Note;
import com.devnotes.infrastructure.persistence.jpa.entity.NoteJpaEntity;
import com.devnotes.infrastructure.persistence.jpa.entity.UserJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class NotePersistenceMapper {
    public NoteJpaEntity toJpaEntity(Note note) {
        NoteJpaEntity noteJpaEntity = new NoteJpaEntity();

        noteJpaEntity.setId(note.getId());
        noteJpaEntity.setTitle(note.getTitle());
        noteJpaEntity.setContent(note.getContent());
        if(note.getAuthor() != null){
            UserJpaEntity authorJpaEntity = new UserJpaEntity();
            authorJpaEntity.setId(note.getAuthor());
            noteJpaEntity.setAuthor(authorJpaEntity);
        }

        return noteJpaEntity;
    }

    public Note toEntity(NoteJpaEntity noteJpaEntity) {
        Note note = new Note();

        note.setId(noteJpaEntity.getId());
        note.setTitle(noteJpaEntity.getTitle());
        note.setContent(noteJpaEntity.getContent());
        if(noteJpaEntity.getAuthor() != null) {
            note.setAuthor(noteJpaEntity.getAuthor().getId());
        }

        return note;
    }
}
