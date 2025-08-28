package com.devnotes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Note {
    private Long id;
    private String title;
    private String content;
    private boolean isActive;
    private Long author;

    public boolean isTitleValid(){
        return !title.isBlank();
    }
    public boolean isAuthorValid(){
        return this.author != null;
    }

    public void desactivate(){
        this.setActive(false);
    }


}
