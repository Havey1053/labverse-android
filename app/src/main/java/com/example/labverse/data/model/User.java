package com.example.labverse.data.model;

public class User {
    private String name;
    private String email;
    private String role;
    private String institution;

    public User() {
    }

    public User(String name, String email, String role, String institution) {
        this.name = name;
        this.email = email;
        this.role = role;
        this.institution = institution;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }
}
