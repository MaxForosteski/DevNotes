package com.devnotes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Note {
    private Long id;
    private String title;
    private String content;
    private boolean isActive;
    private User author;

    public boolean isTitleValid(){
        return !title.isBlank();
    }
    public boolean isAuthorValid(){
        return this.author != null;
    }
}
