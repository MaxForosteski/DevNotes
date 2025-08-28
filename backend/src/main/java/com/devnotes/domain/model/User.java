package com.devnotes.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private boolean isActive;

    public boolean isNameValid(){
        return !this.name.isBlank();
    }

    public boolean isPasswordValid(){
        return !this.password.isBlank();
    }
}
